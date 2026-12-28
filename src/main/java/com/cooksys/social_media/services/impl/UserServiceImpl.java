package com.cooksys.social_media.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cooksys.social_media.dtos.UserResponseDto;
import java.util.Optional;

import com.cooksys.social_media.exceptions.BadRequestException;
import com.cooksys.social_media.dtos.UserRequestDto;
import com.cooksys.social_media.entities.User;
import com.cooksys.social_media.exceptions.BadRequestException;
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

    @Override
    public List<UserResponseDto> getAllUsers() {
        return userMapper.entitiesToDtos(userRepository.findAllByDeletedFalse());
    }

    @Override
    public UserResponseDto createUser(UserRequestDto userRequestDto) {
        validateUserRequest(userRequestDto);

        String username = userRequestDto.getCredentials().getUsername();
        Optional<User> existingUserOpt = userRepository.findByCredentialsUsername(username);
        // if the username exists
        if( existingUserOpt.isPresent() ) {
            // ... but it's already active, throw error
            if( existingUserOpt.get().isDeleted() == false ) {
                throw new BadRequestException("Username " + username + " already belongs to an active user.");
            }
        }

        // either reactivating a previously deleted user or creating a new one
        User newUser = existingUserOpt.isPresent() ? existingUserOpt.get() : userMapper.requestDtoToEntity(userRequestDto);
        newUser.setDeleted(false);

        return userMapper.entityToResponseDto(userRepository.saveAndFlush(newUser));
    }

    private void validateUserRequest(UserRequestDto userRequestDto) {
        if(userRequestDto.getCredentials() == null || userRequestDto.getCredentials().getUsername() == null || userRequestDto.getCredentials().getPassword() == null
            || userRequestDto.getProfile() == null || userRequestDto.getProfile().getEmail() == null ) {
                throw new BadRequestException("Invalid user request, all mandatory field required.");
            }
    }

    private User getUserEntity(String username) {
        return userRepository.findByCredentialsUsernameAndDeletedFalse(username)
                .orElseThrow(() -> new NotFoundException("No user found with username " + username));
    }

    @Override
    public UserResponseDto getUserByUsername(String username) {
        return userMapper.entityToResponseDto(getUserEntity(username));
    }

}
