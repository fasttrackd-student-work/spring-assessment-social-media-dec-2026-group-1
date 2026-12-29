package com.cooksys.social_media.services;

import com.cooksys.social_media.dtos.TweetRequestDto;
import com.cooksys.social_media.dtos.TweetResponseDto;

public interface TweetService {

    TweetResponseDto createTweet(TweetRequestDto tweetRequestDto);
    TweetResponseDto replyTweet(TweetRequestDto tweetRequestDto, Long id);
    TweetResponseDto getTweetById(Long id);

    TweetResponseDto deleteTweet(Long id);

}
