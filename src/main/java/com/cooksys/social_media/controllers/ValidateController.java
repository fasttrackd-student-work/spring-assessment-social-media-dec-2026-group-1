package com.cooksys.social_media.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/validate")
@RequiredArgsConstructor
public class ValidateController {

    @GetMapping("/tag/exists/{label}")
    public boolean tagExists(@PathVariable String label) {
        return false;
    }

    @GetMapping("/username/exists/@{username}")
    public boolean usernameExists(@PathVariable String username) {
        return false;
    }

    @GetMapping("/username/available/@{username}")
    public boolean usernameAvailable(@PathVariable String username) {
        return false;
    }
}
