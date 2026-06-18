package com.caffeine.home.controller;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @GetMapping("/me")
    public Map<String, Object> getCurrentUser(
            @AuthenticationPrincipal OAuth2User principal) {

        if (principal == null) {
            throw new UnauthorizedException();
        }

        String name = principal.getAttribute("name");
        String email = principal.getAttribute("email");

        String picture = principal.getAttribute("picture");

        if (picture == null) {
            picture = principal.getAttribute("avatar_url");
        }

        if (name == null) {
            name = principal.getAttribute("login");
        }

        Map<String, Object> response = new HashMap<>();

        response.put("name", name);
        response.put("email", email);
        response.put("picture", picture);

        // Temporary RPG data
        response.put("level", 1);
        response.put("xp", 0);
        response.put("gold", 0);
        response.put("streak", 0);

        return response;
    }

    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    static class UnauthorizedException extends RuntimeException {}
}