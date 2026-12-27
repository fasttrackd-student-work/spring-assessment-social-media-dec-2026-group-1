package com.cooksys.social_media.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.cooksys.social_media.entities.User;
import com.cooksys.social_media.dtos.UserRequestDto;
import com.cooksys.social_media.dtos.UserResponseDto;


@Mapper(componentModel = "spring", uses = {ProfileMapper.class, CredentialsMapper.class})
public interface UserMapper {

    User requestDtoToEntity(UserRequestDto userRequestDto);

    @Mapping(source = "credentials.username", target = "username")
    UserResponseDto entityToResponseDto(User user);

}

