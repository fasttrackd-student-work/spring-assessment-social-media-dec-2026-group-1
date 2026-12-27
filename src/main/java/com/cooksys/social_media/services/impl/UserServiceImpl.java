package com.cooksys.social_media.services.impl;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cooksys.social_media.exceptions.BadRequestException;
import com.cooksys.social_media.exceptions.NotAuthorizedException;
import com.cooksys.social_media.exceptions.NotFoundException;
import com.cooksys.social_media.dtos.CredentialsDto;
import com.cooksys.social_media.dtos.UserRequestDto;
import com.cooksys.social_media.dtos.UserResponseDto;
import com.cooksys.social_media.entities.User;
import com.cooksys.social_media.mappers.CredentialsMapper;
import com.cooksys.social_media.mappers.ProfileMapper;
import com.cooksys.social_media.mappers.UserMapper;
import com.cooksys.social_media.repositories.UserRepository;
import com.cooksys.social_media.services.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    private final ProfileMapper profileMapper;

    private final CredentialsMapper credentialsMapper;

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

    @Override
    public UserResponseDto updateProfile(UserRequestDto userRequestDto, String username) {
        validateUserRequest(userRequestDto, false);

        // TODO(#108): uncomment when 108 is merged
        // User user = getUserEntity(username);
        // CredentialsDto credentialsDto = credentialsMapper.entityToDto(user.getCredentials());
        // validateCredentials(user, credentialsDto);
        
        // profileMapper.updateProfile(userRequestDto.getProfile(), user.getProfile());
        // return userMapper.entityToResponseDto(userRepository.saveAndFlush(user));

        // TODO(#108): delete when 108 is merged
        return null;
    }

    private void validateUserRequest(UserRequestDto userRequestDto) {
        validateUserRequest(userRequestDto, true);
    }

    private void validateUserRequest(UserRequestDto userRequestDto, boolean requireEmail) {
        if (userRequestDto == null
                || userRequestDto.getCredentials() == null
                || userRequestDto.getCredentials().getUsername() == null
                || userRequestDto.getCredentials().getPassword() == null
                || userRequestDto.getProfile() == null
                || (requireEmail && userRequestDto.getProfile().getEmail() == null)) {
            throw new BadRequestException("Invalid user request, all mandatory fields required.");
        }
    }

}
