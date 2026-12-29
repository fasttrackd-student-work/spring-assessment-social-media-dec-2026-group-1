package com.cooksys.social_media.services;

import com.cooksys.social_media.dtos.TweetRequestDto;
import com.cooksys.social_media.dtos.TweetResponseDto;

import java.util.List;

public interface TweetService {

    TweetResponseDto createTweet(TweetRequestDto tweetRequestDto);
    List<TweetResponseDto> getAllTweets();
    TweetResponseDto getTweetById(Long id);

}
