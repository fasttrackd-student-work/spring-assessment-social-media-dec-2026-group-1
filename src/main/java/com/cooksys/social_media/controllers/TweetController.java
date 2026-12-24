package com.cooksys.social_media.controllers;

import com.cooksys.social_media.dtos.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import com.cooksys.social_media.entities.User;
import com.cooksys.social_media.entities.Hashtag;
import com.cooksys.social_media.entities.Tweet;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/tweets")

public class TweetController {


    @GetMapping
    public List<TweetResponseDto> getAllTweets()
    {
        return null;
    }

    @PostMapping
    public TweetResponseDto createTweet(@RequestBody TweetRequestDto tweetRequestDto)
    {
        return new TweetResponseDto();
    }

    @GetMapping("/tweets/{id}")
    public TweetResponseDto getTweet(@PathVariable Long id)
    {
        return new TweetResponseDto();
    }

    @DeleteMapping("/tweets/{id}")
    public Tweet deleteTweet(@PathVariable Long id)
    {
        return null;
    }

    @PostMapping("/tweets/{id}/like")
    public void likeTweet(@PathVariable Long id)
    {

    }

    @PostMapping("/tweets/{id}/reply")
    public TweetResponseDto replyTweet(@RequestBody TweetRequestDto tweetRequestDto, @PathVariable Long id)
    {
        return new  TweetResponseDto();
    }
    @PostMapping("/tweets/{id}/repost")
    public TweetResponseDto repostTweet(@RequestBody TweetRequestDto tweetRequestDto, @PathVariable Long id)
    {
        return new TweetResponseDto();
    }


    @GetMapping("/tweets/{id}/tags")
    public List<HashtagDto> getHashtags(@PathVariable Long id)
    {
        return null;

    }

    @GetMapping("/tweets/{id}/likes")
    public List<UserResponseDto> getLikes(@PathVariable Long id)
    {
        return null;
    }

    @GetMapping("/tweets/{id}/context")
    public ContextDto getContext(@PathVariable Long id) {
        return new ContextDto();
    }

    @GetMapping("/tweets/{id}/replies")
    public List<TweetResponseDto> getReplies(@PathVariable Long id)
    {
        return null;
    }

    @GetMapping("/tweets/{id}/reposts")
    public List<TweetResponseDto> getReposts(@PathVariable Long id)
    {
        return null;
    }

    @GetMapping("/tweets/{id}/mentions")
    public List<UserResponseDto> getMentions(@PathVariable Long id)
    {
        return null;
    }














}
