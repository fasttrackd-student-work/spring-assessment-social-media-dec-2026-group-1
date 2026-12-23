package com.cooksys.social_media.mappers;

import org.mapstruct.Mapper;

import com.cooksys.social_media.dtos.ProfileDto;
import com.cooksys.social_media.embeddables.Profile;

@Mapper(componentModel = "spring")
public interface ProfileMapper {

    Profile dtoToEntity(ProfileDto profileDto);
    
    ProfileDto entityToDto(Profile entity);
}

