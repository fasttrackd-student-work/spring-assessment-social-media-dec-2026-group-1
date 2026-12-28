package com.cooksys.social_media.services;

import com.cooksys.social_media.dtos.CredentialsDto;
import com.cooksys.social_media.dtos.UserRequestDto;
import com.cooksys.social_media.dtos.UserResponseDto;

public interface UserService {

    UserResponseDto getUserByUsername(String username);
    UserResponseDto createUser( UserRequestDto userRequestDto );
    UserResponseDto deleteUser(String username, CredentialsDto credentialsDto);

    void followUser(CredentialsDto credentialsDto, String username);

}
