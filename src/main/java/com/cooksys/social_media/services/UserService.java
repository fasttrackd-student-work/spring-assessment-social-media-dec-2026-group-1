package com.cooksys.social_media.services;

import com.cooksys.social_media.dtos.CredentialsDto;
import com.cooksys.social_media.dtos.UserRequestDto;
import com.cooksys.social_media.dtos.UserResponseDto;

public interface UserService {

    UserResponseDto createUser( UserRequestDto userRequestDto );

    void unfollowUser(CredentialsDto credentialsDto, String username);

}
