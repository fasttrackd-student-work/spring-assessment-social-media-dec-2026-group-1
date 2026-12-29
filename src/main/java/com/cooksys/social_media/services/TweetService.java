package com.cooksys.social_media.services;

import com.cooksys.social_media.dtos.CredentialsDto;

public interface TweetService {

    void likeTweet(CredentialsDto credentialsDto, Long id);

}
