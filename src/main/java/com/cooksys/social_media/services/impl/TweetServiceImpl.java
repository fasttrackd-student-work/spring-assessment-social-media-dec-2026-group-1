package com.cooksys.social_media.services.impl;

import com.cooksys.social_media.dtos.CredentialsDto;
import com.cooksys.social_media.entities.Tweet;
import com.cooksys.social_media.entities.User;
import com.cooksys.social_media.exceptions.BadRequestException;
import com.cooksys.social_media.exceptions.NotFoundException;
import com.cooksys.social_media.repositories.TweetRepository;
import com.cooksys.social_media.repositories.UserRepository;
import com.cooksys.social_media.validators.CredentialsValidator;
import org.springframework.stereotype.Service;

import com.cooksys.social_media.services.TweetService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TweetServiceImpl implements TweetService {

    private final TweetRepository tweetRepository;

    private final UserRepository userRepository;

    private final CredentialsValidator credentialsValidator;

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

}
