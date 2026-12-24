package com.cooksys.social_media.controllers;

import com.cooksys.social_media.dtos.TweetResponseDto;
import com.cooksys.social_media.dtos.UserRequestDto;
import com.cooksys.social_media.dtos.UserResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import com.cooksys.social_media.entities.User;
import com.cooksys.social_media.entities.Hashtag;
import com.cooksys.social_media.entities.Tweet;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {

    @GetMapping
    public UserResponseDto getAllUsers()
    {
        return new UserResponseDto();
    }

    @PostMapping
    public UserResponseDto createUser(@RequestBody UserRequestDto userRequestDto)
    {
        return new UserResponseDto();
    }

    @GetMapping("/users/@{username}")
    public UserResponseDto getUserByUsername(@PathVariable String username)
    {
        return new UserResponseDto();
    }

    @DeleteMapping("/users/@{username}")
    public User deleteUser(@PathVariable String username)
    {
        return null;
    }

    @PostMapping("/users/@{username}/follow")
    public void followUser(@PathVariable String username)
    {

    }

    @PostMapping("/users/@{username}/unfollow")
    public void unfollowUser(@PathVariable String username)
    {

    }

    @GetMapping("/users/@{username}/feed")
    public List<TweetResponseDto> getUserFeed(@PathVariable String username)
    {
        return null;

    }


    @GetMapping("/users/@{username}/tweets")
    public List<TweetResponseDto> getUserTweets(@PathVariable String username)
    {
        return null;
    }

    @GetMapping("/users/@{username}/mentions")
    public List<TweetResponseDto> getUserMentions(@PathVariable String username)
    {
        return null;
    }

    @GetMapping("/users/@{username}/followers")
    public List<UserResponseDto> getUserFollowers(@PathVariable String username)
    {
        return null;
    }

    @GetMapping("/users/@{username}/following")
    public List<UserResponseDto> getUserFollowing(@PathVariable String username)
    {
        return null;
    }



}
