package com.cooksys.social_media.services.impl;

import com.cooksys.social_media.dtos.CredentialsDto;
import com.cooksys.social_media.entities.Tweet;
import com.cooksys.social_media.entities.User;
import com.cooksys.social_media.exceptions.BadRequestException;
import com.cooksys.social_media.exceptions.NotFoundException;
import com.cooksys.social_media.repositories.TweetRepository;
import com.cooksys.social_media.repositories.UserRepository;
import com.cooksys.social_media.validators.CredentialsValidator;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.cooksys.social_media.dtos.HashtagDto;
import com.cooksys.social_media.mappers.HashtagMapper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import com.cooksys.social_media.dtos.ContextDto;
import com.cooksys.social_media.entities.Hashtag;
import com.cooksys.social_media.repositories.HashtagRepository;
import org.springframework.stereotype.Service;

import com.cooksys.social_media.dtos.TweetRequestDto;
import com.cooksys.social_media.dtos.TweetResponseDto;
import com.cooksys.social_media.dtos.UserResponseDto;
import com.cooksys.social_media.services.TweetService;
import com.cooksys.social_media.mappers.TweetMapper;
import com.cooksys.social_media.mappers.UserMapper;


import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TweetServiceImpl implements TweetService {

    // Used for parsing from regex package
    private static final Pattern HASHTAG_PATTERN = Pattern.compile("#(\\w+)"); // looks for a hashtag symbol and captures what is after #
    private static final Pattern MENTION_PATTERN = Pattern.compile("@(\\w+)"); // looks for a mention symbol and captures what is after @

    private final CredentialsValidator credentialsValidator;

    private final TweetMapper tweetMapper;
    private final TweetRepository tweetRepository;

    private final UserMapper userMapper;
    private final UserRepository userRepository;

    private final HashtagMapper hashtagMapper;
    private final HashtagRepository hashtagRepository;

    @Override
    public void likeTweet(CredentialsDto credentialsDto, Long id) {
        if (credentialsDto == null || credentialsDto.getUsername() == null || credentialsDto.getPassword() == null) {
            throw new BadRequestException("Credentials are required.");
        }

        User user = userRepository.findByCredentialsUsernameAndDeletedFalse(credentialsDto.getUsername())
                .orElseThrow(() -> new BadRequestException("Active user with username " + credentialsDto.getUsername() + " doesn't exist."));
        credentialsValidator.validateCredentials(user, credentialsDto);

        Tweet tweet = tweetRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException("Tweet with id " + id + " doesn't exist."));
        user.getLikedTweets().add(tweet); // likedTweets is a set, so like is only stored one time
        userRepository.saveAndFlush(user);
    }

    @Override
    public TweetResponseDto createTweet(TweetRequestDto tweetRequestDto) {
        
        validateTweetRequest(tweetRequestDto);
        CredentialsDto credentialsDto = tweetRequestDto.getCredentials();
        User user = userRepository.findByCredentialsUsernameAndDeletedFalse(credentialsDto.getUsername())
            .orElseThrow(() -> new BadRequestException("Active user with username " + credentialsDto.getUsername() + " doesn't exist."));
        credentialsValidator.validateCredentials(user, credentialsDto);

        Tweet tweet = tweetMapper.requestDtoToEntity(tweetRequestDto);
        tweet.setAuthor(user); // fills author column (foreign key to user_table)
        parseMentionsAndHashtags(tweet);

        Tweet savedTweet = tweetRepository.saveAndFlush(tweet);
        return tweetMapper.entityToResponseDto(savedTweet);
    }

    public List<TweetResponseDto> getAllTweets()
    {
        return tweetMapper.entitiesToResponseDtos(tweetRepository.findAllByDeletedFalseOrderByPostedDesc());
    }
    
    @Override
    public TweetResponseDto repostTweet(CredentialsDto credentialsDto, Long id) {
        if (credentialsDto == null || credentialsDto.getUsername() == null || credentialsDto.getPassword() == null) {
            throw new BadRequestException("Credentials are required.");
        }

        User user = userRepository.findByCredentialsUsernameAndDeletedFalse(credentialsDto.getUsername())
                .orElseThrow(() -> new BadRequestException("Active user with username " + credentialsDto.getUsername() + " doesn't exist."));
        credentialsValidator.validateCredentials(user, credentialsDto);
        Tweet originalTweet = tweetRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException("Tweet with id " + id + " doesn't exist."));

        Tweet repost = new Tweet(); // repost has no content
        repost.setAuthor(user);
        repost.setRepostOf(originalTweet); // fills repost_of column (foreign key to the original tweet)

        Tweet savedTweet = tweetRepository.saveAndFlush(repost);
        return tweetMapper.entityToResponseDto(savedTweet);
    }

    @Override
    public TweetResponseDto replyTweet(TweetRequestDto tweetRequestDto, Long id) {
        validateTweetRequest(tweetRequestDto);
        CredentialsDto credentialsDto = tweetRequestDto.getCredentials();
        User user = userRepository.findByCredentialsUsernameAndDeletedFalse(credentialsDto.getUsername())
                .orElseThrow(() -> new BadRequestException("Active user with username " + credentialsDto.getUsername() + " doesn't exist."));
        credentialsValidator.validateCredentials(user, credentialsDto);
        Tweet parentTweet = tweetRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException("Tweet with id " + id + " doesn't exist."));

        Tweet reply = tweetMapper.requestDtoToEntity(tweetRequestDto);
        reply.setAuthor(user);
        reply.setInReplyTo(parentTweet); // fills in_reply_to column (foreign key to original tweet)
        parseMentionsAndHashtags(reply); // parses any mentions and hashtags in reply

        Tweet savedTweet = tweetRepository.saveAndFlush(reply);
        return tweetMapper.entityToResponseDto(savedTweet);
    }

    // finds @usernames and #labels from tweet's content and saves them to tweet
    private void parseMentionsAndHashtags(Tweet tweet) {
        String content = tweet.getContent();
        if (content == null) {
            return;
        }

        Set<String> mentionSet = getMatches(MENTION_PATTERN, content);
        Set<String> hashtagSet = getMatches(HASHTAG_PATTERN, content);
        addMentions(tweet, mentionSet);
        addHashtags(tweet, hashtagSet);
    }

    // uses Matcher to check if content matches the pattern
    private Set<String> getMatches(Pattern pattern, String content) {
        Set<String> matches = new HashSet<>();
        Matcher matcher = pattern.matcher(content);
        while (matcher.find()) {
            matches.add(matcher.group(1)); // adds 1st capturing group to set
        }
        return matches;
    }

    private void addMentions(Tweet tweet, Set<String> usernames) {
        for (String username : usernames) {
            Optional<User> existingUserOpt = userRepository.findByCredentialsUsernameAndDeletedFalse(username);
            if (existingUserOpt.isPresent()) {
                tweet.getMentionedUsers().add(existingUserOpt.get());
            }
        }
    }

    private void addHashtags(Tweet tweet, Set<String> hashtags) {
        for (String label : hashtags) {
            Optional<Hashtag> existingHashtagOpt = hashtagRepository.findByLabelIgnoreCase(label);

            Hashtag hashtag;
            if (existingHashtagOpt.isPresent()) {
                hashtag = existingHashtagOpt.get();
                hashtag.setLastUsed(Timestamp.valueOf(LocalDateTime.now())); // updates lastUsed to current time
            } else {
                hashtag = new Hashtag();
                hashtag.setLabel(label);
            }

            tweet.getHashtags().add(hashtagRepository.saveAndFlush(hashtag));
        }
    }

    private void validateTweetRequest(TweetRequestDto tweetRequestDto) {
        if( tweetRequestDto == null || tweetRequestDto.getContent() == null ) {
            throw new BadRequestException("Request must contain content field.");
        }

        if( tweetRequestDto.getCredentials() == null ) {
            throw new BadRequestException("Request must contain credentials.");
        }
    }

    // get only active tweets
    private Tweet getTweetEntity(Long id)
    {
        return tweetRepository.findByIdAndDeletedFalse(id).orElseThrow(() -> new NotFoundException("No tweet found with this id " + id));
    }

    // get both active and deleted tweets
    private Tweet getTweetEntityAnyStatus(Long id)
    {
        return tweetRepository.findById(id).orElseThrow(() -> new NotFoundException("No tweet found with this id " + id));

    }

    @Override
    public TweetResponseDto getTweetById(Long id) {
        return tweetMapper.entityToResponseDto(getTweetEntity(id));
    }

    @Override
    public TweetResponseDto deleteTweet(CredentialsDto credentialsDto, Long id) {
        Tweet deletedTweet = getTweetEntityAnyStatus(id);

        if (deletedTweet.isDeleted())
        {
            throw new NotFoundException("This tweet is already deleted.");
        }

        User tweetAuthor = deletedTweet.getAuthor();

        // check if user is authorized to delete tweet
        credentialsValidator.validateCredentials(tweetAuthor, credentialsDto);

        if (tweetAuthor.isDeleted()) {
            throw new BadRequestException("The author of this tweet is deleted.");
        }



        deletedTweet.setDeleted(true);
        tweetRepository.saveAndFlush(deletedTweet);

        return tweetMapper.entityToResponseDto(deletedTweet);
    }

    @Override
    public List<HashtagDto> getTweetHashtags(Long id)
    {
        Tweet tweet = getTweetEntity(id);
        List<Hashtag> hashtags = new ArrayList<>(tweet.getHashtags());
        return hashtagMapper.entitiesToDtos(hashtags);

    }

    public List<UserResponseDto> getLikes(Long id) {
        Tweet tweet = getTweetEntity(id);
        return userMapper.entitiesToDtos(userRepository.findAllByLikedTweetsIdAndDeletedFalse(tweet.getId()));
    }
    
    @Override
    public ContextDto getContext(Long id) {
        Tweet target = getTweetEntity(id);

        // before: chain of tweets it replies to
        List<Tweet> before = new ArrayList<>();
        collectInRepliesTo(target, before);
        sortOldestFirst(before);

        // after: every reply below it, including replies to replies
        List<Tweet> after = new ArrayList<>();
        collectReplies(target, after);
        sortOldestFirst(after);

        ContextDto context = new ContextDto();
        context.setTarget(tweetMapper.entityToResponseDto(target));
        context.setBefore(tweetMapper.entitiesToResponseDtos(before));
        context.setAfter(tweetMapper.entitiesToResponseDtos(after));
        return context;
    }

    // walks up the chain of inReplyTo links
    private void collectInRepliesTo(Tweet tweet, List<Tweet> result) {
        Tweet current = tweet.getInReplyTo();
        while (current != null) {
            if (!current.isDeleted()) {
                result.add(current);
            }
            current = current.getInReplyTo(); // move one step up the chain
        }
    }

    // collect every reply below the target, at any depth
    private void collectReplies(Tweet tweet, List<Tweet> result) {
        for (Tweet reply : tweet.getReplies()) {
            if (!reply.isDeleted()) {
                result.add(reply);
            }
            collectReplies(reply, result); // go one level deeper (recursion)
        }
    }

    // sorts tweets from oldest to newest by the posted time
    // List.sort() already sorts in descending order
    private void sortOldestFirst(List<Tweet> tweets) {
        tweets.sort((a, b) -> a.getPosted().compareTo(b.getPosted()));
    }

    public List<UserResponseDto> getMentions(Long id) {
        Tweet tweet = getTweetEntity(id);
        List<User> activeUsers = new ArrayList<>();

        for (User user : tweet.getMentionedUsers()) {
            if (!user.isDeleted()) {
                activeUsers.add(user);
            }
        }

        return userMapper.entitiesToDtos(activeUsers);
    }

    @Override
    public List<TweetResponseDto> getReposts(Long id)
    {
        Tweet tweet = getTweetEntity(id);
        if (tweet.isDeleted()) {
            throw new NotFoundException("No such active tweet exists");
        }

        return tweetMapper.entitiesToResponseDtos(tweetRepository.findAllByRepostOfAndDeletedFalseAndAuthorDeletedFalseOrderByPostedDesc(tweet));
    }


    
    public List<TweetResponseDto> getReplies(Long id) {
        Tweet tweet = getTweetEntity(id);
        return tweetMapper.entitiesToResponseDtos(
                tweetRepository.findAllByInReplyToAndDeletedFalseAndAuthorDeletedFalseOrderByPostedDesc(tweet));
    }

}
