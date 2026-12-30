package com.cooksys.social_media.services;

import com.cooksys.social_media.dtos.ContextDto;
import java.util.List;

import com.cooksys.social_media.dtos.CredentialsDto;
import com.cooksys.social_media.dtos.TweetRequestDto;
import com.cooksys.social_media.dtos.TweetResponseDto;
import com.cooksys.social_media.dtos.UserResponseDto;
import com.cooksys.social_media.dtos.HashtagDto;


import java.util.List;

import java.util.List;

public interface TweetService {
    void likeTweet(CredentialsDto credentialsDto, Long id);
    TweetResponseDto createTweet(TweetRequestDto tweetRequestDto);
    List<TweetResponseDto> getAllTweets();
    TweetResponseDto repostTweet(CredentialsDto credentialsDto, Long id);
    TweetResponseDto replyTweet(TweetRequestDto tweetRequestDto, Long id);
    TweetResponseDto getTweetById(Long id);
    TweetResponseDto deleteTweet(CredentialsDto credentialsDto, Long id);
    List<UserResponseDto> getLikes(Long id);
    ContextDto getContext(Long id);
    List<UserResponseDto> getMentions(Long id);
    List<TweetResponseDto> getReplies(Long id);
    List<HashtagDto> getTweetHashtags(Long id);

    List<TweetResponseDto> getReposts(Long id);

}
