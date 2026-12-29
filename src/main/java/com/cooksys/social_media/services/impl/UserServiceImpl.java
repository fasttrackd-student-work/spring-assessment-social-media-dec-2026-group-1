package com.cooksys.social_media.services.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.cooksys.social_media.dtos.CredentialsDto;
import com.cooksys.social_media.dtos.TweetResponseDto;
import com.cooksys.social_media.dtos.UserRequestDto;
import com.cooksys.social_media.dtos.UserResponseDto;
import com.cooksys.social_media.entities.User;
import com.cooksys.social_media.mappers.ProfileMapper;
import com.cooksys.social_media.exceptions.BadRequestException;
import com.cooksys.social_media.exceptions.NotAuthorizedException;
import com.cooksys.social_media.exceptions.NotFoundException;
import com.cooksys.social_media.mappers.TweetMapper;
import com.cooksys.social_media.mappers.UserMapper;
import com.cooksys.social_media.repositories.TweetRepository;
import com.cooksys.social_media.repositories.UserRepository;
import com.cooksys.social_media.services.UserService;
import com.cooksys.social_media.validators.CredentialsValidator;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final TweetRepository tweetRepository;
    private final TweetMapper tweetMapper;

    private final ProfileMapper profileMapper;

    private final CredentialsValidator credentialsValidator;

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

            if (!existingUserOpt.get().getCredentials().getPassword()
                    .equals(userRequestDto.getCredentials().getPassword())) {
                throw new BadRequestException("Username " + username + " is already taken.");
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

        User user = getUserEntity(username);
        credentialsValidator.validateCredentials(user, userRequestDto.getCredentials());
        
        profileMapper.updateProfile(userRequestDto.getProfile(), user.getProfile());
        return userMapper.entityToResponseDto(userRepository.saveAndFlush(user));
    }

    @Override
    public void unfollowUser(CredentialsDto credentialsDto, String username) {
        User follower = getAuthorizedUser(credentialsDto);
        User userToUnfollow = getUserEntity(username);

        // check if follower is not following the user
        if (!follower.getFollowing().contains(userToUnfollow)) {
            throw new BadRequestException("User is not following " + username);
        }

        userToUnfollow.getFollowers().remove(follower); // remove followers to the following user
        userRepository.saveAndFlush(userToUnfollow);
    }

    @Override
    public void followUser(CredentialsDto credentialsDto, String username) {
        User follower = getAuthorizedUser(credentialsDto);
        User following = getUserEntity(username);

        // check if follower is already following the user
        if (follower.getFollowing().contains(following)) {
            throw new BadRequestException("User is already following " + username);
        }

        following.getFollowers().add(follower); // add followers to the following user
        userRepository.saveAndFlush(following);
    }

    @Override
    public List<UserResponseDto> getUserFollowers(String username) {
        User user = getUserEntity(username);
        return getActiveUserDtos(user.getFollowers());
    }

    @Override
    public List<UserResponseDto> getUserFollowing(String username) {
        User user = getUserEntity(username);
        return getActiveUserDtos(user.getFollowing());
    }

    private List<UserResponseDto> getActiveUserDtos(Set<User> users) {
        List<UserResponseDto> activeUsers = new ArrayList<>();
        for (User user : users) {
            if (!user.isDeleted()) {
                activeUsers.add(userMapper.entityToResponseDto(user));
            }
        }
        return activeUsers;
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

    private void validateCredentials(CredentialsDto credentialsDto) {
        // check if credentials are missing
        if (credentialsDto == null || credentialsDto.getUsername() == null || credentialsDto.getPassword() == null) {
            throw new BadRequestException("Invalid credentials, all mandatory field required.");
        }
    }

    private User getAuthorizedUser(CredentialsDto credentialsDto) {
        validateCredentials(credentialsDto);
        Optional<User> existingUserOpt = userRepository.findByCredentialsUsernameAndDeletedFalse(credentialsDto.getUsername());

        // check if credentials match the user
        if (existingUserOpt.isEmpty()
        || !existingUserOpt.get().getCredentials().getPassword().equals(credentialsDto.getPassword())) {
            throw new NotAuthorizedException("Credentials does not match the user.");
        }

        return existingUserOpt.get();
    }


    private User getUserEntity(String username) {
        return userRepository.findByCredentialsUsernameAndDeletedFalse(username)
                .orElseThrow(() -> new NotFoundException("No user found with username " + username));
    }

    @Override
    public UserResponseDto getUserByUsername(String username) {
        return userMapper.entityToResponseDto(getUserEntity(username));
    }

    private void validateCredentials(User user, CredentialsDto credentialsDto) {
        if (credentialsDto.getUsername() == null || credentialsDto.getPassword() == null) {
            throw new BadRequestException("Username and password are required");
        }

        if (!user.getCredentials().getUsername().equals(credentialsDto.getUsername())
                || !user.getCredentials().getPassword().equals(credentialsDto.getPassword())) {
            throw new NotAuthorizedException("Username or password is incorrect");
        }
    }

    @Override
    public UserResponseDto deleteUser(String username, CredentialsDto credentialsDto) {
        User userToDelete = getUserEntity(username);
        validateCredentials(userToDelete, credentialsDto);

        userToDelete.setDeleted(true);
        userRepository.saveAndFlush(userToDelete);

        return userMapper.entityToResponseDto(userToDelete);
    }

    @Override
    public List<TweetResponseDto> getUserTweets(String username) {
        User user = getUserEntity(username);
        return tweetMapper
                .entitiesToResponseDtos(tweetRepository.findAllByAuthorAndDeletedFalseOrderByPostedDesc(user));
    }

    @Override
    public List<TweetResponseDto> getUserMentions(String username) {
        User user = getUserEntity(username);
        return tweetMapper.entitiesToResponseDtos(
                tweetRepository.findAllByMentionedUsersAndDeletedFalseAndAuthorDeletedFalseOrderByPostedDesc(user));
    }

    @Override
    public List<TweetResponseDto> getUserFeed(String username) {
        User user = getUserEntity(username);

        List<User> authors = new ArrayList<>(user.getFollowing());
        authors.add(user);

        return tweetMapper.entitiesToResponseDtos(
                tweetRepository.findAllByAuthorInAndDeletedFalseAndAuthorDeletedFalseOrderByPostedDesc(authors));
    }

}
