package com.cooksys.social_media.validators;

import org.springframework.stereotype.Component;

import com.cooksys.social_media.dtos.CredentialsDto;
import com.cooksys.social_media.entities.User;
import com.cooksys.social_media.exceptions.BadRequestException;
import com.cooksys.social_media.exceptions.NotAuthorizedException;

@Component
public class CredentialsValidator {

    public boolean existsWithRequiredFields(CredentialsDto credentialsDto) {
        return credentialsDto != null
                && credentialsDto.getUsername() != null
                && credentialsDto.getPassword() != null;
    }

    public boolean passwordsMatch(User user, CredentialsDto credentialsDto) {
        return user.getCredentials().getPassword()
                .equals(credentialsDto.getPassword());
    }

    public void validateCredentialsFields(CredentialsDto credentialsDto) {
        if (!existsWithRequiredFields(credentialsDto)) {
            throw new BadRequestException(
                    "Invalid credentials, all mandatory fields required.");
        }
    }
    
    public void validateCredentials(User user, CredentialsDto credentialsDto) {
        
        if( user == null || credentialsDto == null ) {
            throw new BadRequestException("User and credentials are required");
        }
        
        if (!existsWithRequiredFields(credentialsDto)) {
            throw new BadRequestException("Username and password are required");
        }

        if (!user.getCredentials().getUsername().equals(credentialsDto.getUsername())
                || !passwordsMatch(user, credentialsDto)) {
            throw new NotAuthorizedException("Username or password is incorrect");
        }
    }

}
