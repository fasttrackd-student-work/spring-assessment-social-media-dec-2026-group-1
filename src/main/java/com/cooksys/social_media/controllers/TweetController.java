package com.cooksys.social_media.controllers;

import com.cooksys.social_media.dtos.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import com.cooksys.social_media.entities.User;
import com.cooksys.social_media.entities.Hashtag;
import com.cooksys.social_media.entities.Tweet;
import com.cooksys.social_media.services.TweetService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/tweets")
public class TweetController {

    private final TweetService tweetService;

    @GetMapping
    public List<TweetResponseDto> getAllTweets()
    {
        return tweetService.getAllTweets();
    }

    @PostMapping
    public TweetResponseDto createTweet(@RequestBody TweetRequestDto tweetRequestDto)
    {
        return tweetService.createTweet(tweetRequestDto);
    }

    @GetMapping("/{id}")
    public TweetResponseDto getTweetById(@PathVariable Long id)
    {
        return tweetService.getTweetById(id);
    }

    @DeleteMapping("/{id}")
    public TweetResponseDto deleteTweet(@RequestBody CredentialsDto credentialsDto, @PathVariable Long id)
    {
        return tweetService.deleteTweet(credentialsDto, id);
    }

    @PostMapping("/{id}/like")
    public void likeTweet(@RequestBody CredentialsDto credentialsDto, @PathVariable Long id)
    {
        tweetService.likeTweet(credentialsDto, id);
    }

    @PostMapping("/{id}/reply")
    public TweetResponseDto replyTweet(@RequestBody TweetRequestDto tweetRequestDto, @PathVariable Long id)
    {
        return tweetService.replyTweet(tweetRequestDto, id);
    }
    @PostMapping("/{id}/repost")
    public TweetResponseDto repostTweet(@RequestBody CredentialsDto credentialsDto, @PathVariable Long id)
    {
        return tweetService.repostTweet(credentialsDto, id);
    }


    @GetMapping("/{id}/tags")
    public List<HashtagDto> getTweetHashtags(@PathVariable Long id)
    {
        return tweetService.getTweetHashtags(id);

    }

    @GetMapping("/{id}/likes")
    public List<UserResponseDto> getLikes(@PathVariable Long id)
    {
        return tweetService.getLikes(id);
    }

    @GetMapping("/{id}/context")
    public ContextDto getContext(@PathVariable Long id)
    {
        return tweetService.getContext(id);
    }

    @GetMapping("/{id}/replies")
    public List<TweetResponseDto> getReplies(@PathVariable Long id)
    {
        return tweetService.getReplies(id);
    }

    @GetMapping("/{id}/reposts")
    public List<TweetResponseDto> getReposts(@PathVariable Long id)
    {
        return tweetService.getReposts(id);
    }

    @GetMapping("/{id}/mentions")
    public List<UserResponseDto> getMentions(@PathVariable Long id)
    {
        return tweetService.getMentions(id);
    }

}

