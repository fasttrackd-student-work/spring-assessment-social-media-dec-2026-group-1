package com.cooksys.social_media.controllers;

import com.cooksys.social_media.dtos.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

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
        return null;
    }

    @PostMapping
    public TweetResponseDto createTweet(@RequestBody TweetRequestDto tweetRequestDto)
    {
        return new TweetResponseDto();
    }

    @GetMapping("/{id}")
    public TweetResponseDto getTweet(@PathVariable Long id)
    {
        return new TweetResponseDto();
    }

    @DeleteMapping("/{id}")
    public TweetResponseDto deleteTweet(@RequestBody CredentialsDto credentialsDto, @PathVariable Long id)
    {
        return new TweetResponseDto();
    }

    @PostMapping("/{id}/like")
    public void likeTweet(@RequestBody CredentialsDto credentialsDto, @PathVariable Long id)
    {
        tweetService.likeTweet(credentialsDto, id);
    }

    @PostMapping("/{id}/reply")
    public TweetResponseDto replyTweet(@RequestBody TweetRequestDto tweetRequestDto, @PathVariable Long id)
    {
        return new  TweetResponseDto();
    }
    @PostMapping("/{id}/repost")
    public TweetResponseDto repostTweet(@RequestBody CredentialsDto credentialsDto, @PathVariable Long id)
    {
        return new TweetResponseDto();
    }


    @GetMapping("/{id}/tags")
    public List<HashtagDto> getHashtags(@PathVariable Long id)
    {
        return null;

    }

    @GetMapping("/{id}/likes")
    public List<UserResponseDto> getLikes(@PathVariable Long id)
    {
        return null;
    }

    @GetMapping("/{id}/context")
    public ContextDto getContext(@PathVariable Long id) {
        return new ContextDto();
    }

    @GetMapping("/{id}/replies")
    public List<TweetResponseDto> getReplies(@PathVariable Long id)
    {
        return null;
    }

    @GetMapping("/{id}/reposts")
    public List<TweetResponseDto> getReposts(@PathVariable Long id)
    {
        return null;
    }

    @GetMapping("/{id}/mentions")
    public List<UserResponseDto> getMentions(@PathVariable Long id)
    {
        return null;
    }

}

