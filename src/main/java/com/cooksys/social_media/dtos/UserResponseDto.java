package com.cooksys.social_media.dtos;

import java.sql.Timestamp;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class UserResponseDto {
    
    private String username;

    // TODO(#7): Uncomment this once ProfileDto is implemented.
    // private ProfileDto profile;

    private Timestamp joined;
}
