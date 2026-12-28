package com.cooksys.social_media.services;

public interface ValidateService {

    public boolean tagExists(String label);
    public boolean usernameExists(String username);

}
