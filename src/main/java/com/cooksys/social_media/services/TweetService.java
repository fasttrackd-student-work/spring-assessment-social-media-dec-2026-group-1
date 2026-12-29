package com.cooksys.social_media.services;

import com.cooksys.social_media.dtos.CredentialsDto;
import com.cooksys.social_media.dtos.HashtagDto;
import com.cooksys.social_media.dtos.TweetRequestDto;
import com.cooksys.social_media.dtos.TweetResponseDto;

import java.util.List;

public interface TweetService {

    TweetResponseDto createTweet(TweetRequestDto tweetRequestDto);
    TweetResponseDto repostTweet(CredentialsDto credentialsDto, Long id);
    TweetResponseDto replyTweet(TweetRequestDto tweetRequestDto, Long id);
    TweetResponseDto getTweetById(Long id);

    TweetResponseDto deleteTweet(Long id);

    List<HashtagDto> getTweetHashtags(Long id);
}
