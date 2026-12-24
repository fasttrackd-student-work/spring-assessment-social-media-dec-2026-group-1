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

<<<<<<< Updated upstream
    @GetMapping("/tweets/{id}")
=======
    @GetMapping("/{id}")
>>>>>>> Stashed changes
    public TweetResponseDto getTweet(@PathVariable Long id)
    {
        return new TweetResponseDto();
    }

<<<<<<< Updated upstream
    @DeleteMapping("/tweets/{id}")
    public Tweet deleteTweet(@PathVariable Long id)
    {
        return null;
    }

    @PostMapping("/tweets/{id}/like")
=======
    @DeleteMapping("/{id}")
    public TweetResponseDto deleteTweet(@PathVariable Long id)
    {
        return new TweetResponseDto();
    }

    @PostMapping("/{id}/like")
>>>>>>> Stashed changes
    public void likeTweet(@PathVariable Long id)
    {

    }

<<<<<<< Updated upstream
    @PostMapping("/tweets/{id}/reply")
=======
    @PostMapping("/{id}/reply")
>>>>>>> Stashed changes
    public TweetResponseDto replyTweet(@RequestBody TweetRequestDto tweetRequestDto, @PathVariable Long id)
    {
        return new  TweetResponseDto();
    }
<<<<<<< Updated upstream
    @PostMapping("/tweets/{id}/repost")
=======
    @PostMapping("/{id}/repost")
>>>>>>> Stashed changes
    public TweetResponseDto repostTweet(@RequestBody TweetRequestDto tweetRequestDto, @PathVariable Long id)
    {
        return new TweetResponseDto();
    }


<<<<<<< Updated upstream
    @GetMapping("/tweets/{id}/tags")
=======
    @GetMapping("/{id}/tags")
>>>>>>> Stashed changes
    public List<HashtagDto> getHashtags(@PathVariable Long id)
    {
        return null;

    }

<<<<<<< Updated upstream
    @GetMapping("/tweets/{id}/likes")
=======
    @GetMapping("/{id}/likes")
>>>>>>> Stashed changes
    public List<UserResponseDto> getLikes(@PathVariable Long id)
    {
        return null;
    }

<<<<<<< Updated upstream
    @GetMapping("/tweets/{id}/context")
=======
    @GetMapping("/{id}/context")
>>>>>>> Stashed changes
    public ContextDto getContext(@PathVariable Long id) {
        return new ContextDto();
    }

<<<<<<< Updated upstream
    @GetMapping("/tweets/{id}/replies")
=======
    @GetMapping("/{id}/replies")
>>>>>>> Stashed changes
    public List<TweetResponseDto> getReplies(@PathVariable Long id)
    {
        return null;
    }

<<<<<<< Updated upstream
    @GetMapping("/tweets/{id}/reposts")
=======
    @GetMapping("/{id}/reposts")
>>>>>>> Stashed changes
    public List<TweetResponseDto> getReposts(@PathVariable Long id)
    {
        return null;
    }

<<<<<<< Updated upstream
    @GetMapping("/tweets/{id}/mentions")
=======
    @GetMapping("/{id}/mentions")
>>>>>>> Stashed changes
    public List<UserResponseDto> getMentions(@PathVariable Long id)
    {
        return null;
    }

<<<<<<< Updated upstream













}
=======
}

>>>>>>> Stashed changes
