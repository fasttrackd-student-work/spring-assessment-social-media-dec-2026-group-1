package com.cooksys.social_media.controllers;

import java.util.List;

import com.cooksys.social_media.dtos.HashtagDto;
import com.cooksys.social_media.dtos.TweetResponseDto;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/tags")
public class HashtagController {
    
    @GetMapping
    public List<HashtagDto> getHashtags() {
        return null;
    }

    @GetMapping("/{label}")
    public List<TweetResponseDto> getTweetsWithHashtag(@PathVariable String label) {
        return null;
    }
}
