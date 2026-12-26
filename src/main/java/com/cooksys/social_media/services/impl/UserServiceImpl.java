package com.cooksys.social_media.services.impl;

import org.springframework.stereotype.Service;

import com.cooksys.social_media.dtos.UserResponseDto;
import com.cooksys.social_media.entities.User;
import com.cooksys.social_media.exceptions.NotFoundException;
import com.cooksys.social_media.mappers.UserMapper;
import com.cooksys.social_media.repositories.UserRepository;
import com.cooksys.social_media.services.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    private User getUserEntity(String username) {
        return userRepository.findByCredentialsUsernameAndDeletedFalse(username)
                .orElseThrow(() -> new NotFoundException("No user found with username " + username));
    }

    @Override
    public UserResponseDto getUserByUsername(String username) {
        return userMapper.entityToResponseDto(getUserEntity(username));
    }

}
