package com.cooksys.social_media.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cooksys.social_media.dtos.HashtagDto;
import com.cooksys.social_media.dtos.TweetResponseDto;
import com.cooksys.social_media.entities.Hashtag;
import com.cooksys.social_media.exceptions.NotFoundException;
import com.cooksys.social_media.mappers.HashtagMapper;
import com.cooksys.social_media.mappers.TweetMapper;
import com.cooksys.social_media.repositories.HashtagRepository;
import com.cooksys.social_media.repositories.TweetRepository;
import com.cooksys.social_media.services.HashtagService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HashtagServiceImpl implements HashtagService {

    private final HashtagRepository hashtagRepository;
    private final HashtagMapper hashtagMapper;
    private final TweetRepository tweetRepository;
    private final TweetMapper tweetMapper;

    @Override
    public List<HashtagDto> getHashtags() {
        return hashtagMapper.entitiesToDtos(hashtagRepository.findAll());
    }

    @Override
    public List<TweetResponseDto> getTweetsWithHashtag(String label) {
        Hashtag hashtag = hashtagRepository.findByLabelIgnoreCase(label)
                .orElseThrow(() -> new NotFoundException("No hashtag found with label: " + label));
        return tweetMapper.entitiesToResponseDtos(
                tweetRepository.findAllByHashtagsAndDeletedFalseAndAuthorDeletedFalseOrderByPostedDesc(hashtag));
    }

}
