package com.cooksys.social_media.services;

import com.cooksys.social_media.dtos.UserResponseDto;

public interface UserService {

    UserResponseDto getUserByUsername(String username);

}
