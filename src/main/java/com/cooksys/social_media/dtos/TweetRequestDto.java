package com.cooksys.social_media.dtos;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class TweetRequestDto {
    
    private String content;

    // TODO(#6): Uncomment after CredentialsDto is implemented.
    //private CredentialsDto credentials;
}