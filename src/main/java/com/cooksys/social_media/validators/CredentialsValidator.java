package com.cooksys.social_media.validators;

import org.springframework.stereotype.Component;

import com.cooksys.social_media.dtos.CredentialsDto;
import com.cooksys.social_media.entities.User;
import com.cooksys.social_media.exceptions.BadRequestException;
import com.cooksys.social_media.exceptions.NotAuthorizedException;

@Component
public class CredentialsValidator {

    public void validateCredentials(User user, CredentialsDto credentialsDto) {
        
        if( user == null || credentialsDto == null ) {
            throw new BadRequestException("User and credentials are required");
        }
        
        if (credentialsDto.getUsername() == null || credentialsDto.getPassword() == null) {
            throw new BadRequestException("Username and password are required");
        }

        if (!user.getCredentials().getUsername().equals(credentialsDto.getUsername())
                || !user.getCredentials().getPassword().equals(credentialsDto.getPassword())) {
            throw new NotAuthorizedException("Username or password is incorrect");
        }
    }

}
