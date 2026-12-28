package com.cooksys.social_media.services.impl;


import com.cooksys.social_media.repositories.HashtagRepository;
import com.cooksys.social_media.services.ValidateService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ValidateServiceImpl implements ValidateService
{
    private final HashtagRepository hashtagRepository;

    @Override
    public boolean tagExists(String label) {
        return !hashtagRepository.findAllByLabelIgnoreCase(label).isEmpty();
    }

}
