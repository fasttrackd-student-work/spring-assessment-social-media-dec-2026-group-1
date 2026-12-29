package com.cooksys.social_media.services;

import java.util.List;

import com.cooksys.social_media.dtos.CredentialsDto;
import com.cooksys.social_media.dtos.TweetResponseDto;
import com.cooksys.social_media.dtos.UserRequestDto;
import com.cooksys.social_media.dtos.UserResponseDto;

public interface UserService {

    List<UserResponseDto> getAllUsers();
    UserResponseDto getUserByUsername(String username);
    UserResponseDto createUser( UserRequestDto userRequestDto );
    UserResponseDto deleteUser(String username, CredentialsDto credentialsDto);
    List<TweetResponseDto> getUserTweets(String username);
    List<TweetResponseDto> getUserMentions(String username);
    List<TweetResponseDto> getUserFeed(String username);

    void unfollowUser(CredentialsDto credentialsDto, String username);
    void followUser(CredentialsDto credentialsDto, String username);
    List<UserResponseDto> getUserFollowers(String username);
    List<UserResponseDto> getUserFollowing(String username);

    UserResponseDto updateProfile( UserRequestDto userRequestDto, String username );

}
