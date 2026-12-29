package com.cooksys.social_media.services;

import com.cooksys.social_media.dtos.TweetRequestDto;
import com.cooksys.social_media.dtos.TweetResponseDto;
import com.cooksys.social_media.dtos.CredentialsDto;

public interface TweetService {
    void likeTweet(CredentialsDto credentialsDto, Long id);
    TweetResponseDto createTweet(TweetRequestDto tweetRequestDto);
    TweetResponseDto getTweetById(Long id);

    TweetResponseDto deleteTweet(Long id);

}
