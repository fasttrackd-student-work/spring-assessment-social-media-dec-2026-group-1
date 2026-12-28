package com.cooksys.social_media.services.impl;


import com.cooksys.social_media.repositories.HashtagRepository;
import com.cooksys.social_media.repositories.UserRepository;
import com.cooksys.social_media.services.ValidateService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ValidateServiceImpl implements ValidateService
{
    private final HashtagRepository hashtagRepository;
    private final UserRepository userRepository;

    @Override
    public boolean tagExists(String label) {
        return !hashtagRepository.findAllByLabelIgnoreCase(label).isEmpty();
    }

    @Override
    public boolean usernameExists(String username) {
        return userRepository.findByCredentialsUsernameAndDeletedFalse(username).isPresent();
    }

    @Override
    public boolean usernameAvailable(String username) {
        return !userRepository.findByCredentialsUsernameAndDeletedFalse(username).isPresent();
    }
}
