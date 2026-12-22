package com.cooksys.social_media.dtos;

import java.security.Timestamp;

import org.hibernate.annotations.CreationTimestamp;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class HashtagDto {
    
    private String label;

    @CreationTimestamp
    private Timestamp firstUsed;

    private Timestamp lastUsed;
}
