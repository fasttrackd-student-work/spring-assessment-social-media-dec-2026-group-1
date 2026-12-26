package com.cooksys.social_media.mappers;

import java.util.List;

import org.mapstruct.Mapper;

import com.cooksys.social_media.entities.User;
import com.cooksys.social_media.dtos.UserRequestDto;
import com.cooksys.social_media.dtos.UserResponseDto;


@Mapper(componentModel = "spring")
public interface UserMapper {

    User requestDtoToEntity(UserRequestDto userRequestDto);

    List<UserResponseDto> entitiesToDtos(List<User> users);

    UserResponseDto entityToResponseDto(User user);

}

