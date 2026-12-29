package com.cooksys.social_media.mappers;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.cooksys.social_media.dtos.ProfileDto;
import com.cooksys.social_media.embeddables.Profile;

@Mapper(componentModel = "spring")
public interface ProfileMapper {

    Profile dtoToEntity(ProfileDto profileDto);
    
    ProfileDto entityToDto(Profile entity);

    // modifies the given profile to match the given profileDto
    // ignores null values in profileDto (retains the existing field values in the profile)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateProfile(ProfileDto profileDto, @MappingTarget Profile profile);
}

