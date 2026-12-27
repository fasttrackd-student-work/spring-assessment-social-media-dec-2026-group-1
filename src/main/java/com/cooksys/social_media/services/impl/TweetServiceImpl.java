package com.cooksys.social_media.services.impl;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cooksys.social_media.dtos.CredentialsDto;
import com.cooksys.social_media.dtos.TweetRequestDto;
import com.cooksys.social_media.dtos.TweetResponseDto;
import com.cooksys.social_media.entities.Tweet;
import com.cooksys.social_media.entities.User;
import com.cooksys.social_media.services.TweetService;
import com.cooksys.social_media.validators.CredentialsValidator;
import com.cooksys.social_media.exceptions.BadRequestException;
import com.cooksys.social_media.mappers.TweetMapper;
import com.cooksys.social_media.repositories.TweetRepository;
import com.cooksys.social_media.repositories.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TweetServiceImpl implements TweetService {
    
    private final CredentialsValidator credentialsValidator;

    private final TweetMapper tweetMapper;
    private final TweetRepository tweetRepository;

    private final UserRepository userRepository;

    @Override
    public TweetResponseDto createTweet(TweetRequestDto tweetRequestDto) {
        
        validateTweetRequest(tweetRequestDto);
        CredentialsDto credentialsDto = tweetRequestDto.getCredentials();
        User user = userRepository.findByCredentialsUsernameAndDeletedFalse(credentialsDto.getUsername())
            .orElseThrow(() -> new BadRequestException("Active user with username " + credentialsDto.getUsername() + " doesn't exist."));
        credentialsValidator.validateCredentials(user, credentialsDto);

        Tweet newTweet = tweetRepository.saveAndFlush(tweetMapper.requestDtoToEntity(tweetRequestDto));
        return tweetMapper.entityToResponseDto(newTweet);
    }

    private void validateTweetRequest(TweetRequestDto tweetRequestDto) {
        if( tweetRequestDto == null || tweetRequestDto.getContent() == null ) {
            throw new BadRequestException("Request must contain content field.");
        }

        if( tweetRequestDto.getCredentials() == null ) {
            throw new BadRequestException("Request must contain credentials.");
        }
    }
}
