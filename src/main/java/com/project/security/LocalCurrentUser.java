package com.project.security;

import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import com.project.entities.User;
import com.project.repositories.UserRepository;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@Component
@Profile("local-crud")
@RequiredArgsConstructor
public class LocalCurrentUser implements CurrentUser {

    private final UserRepository userRepository;

    private final HttpServletRequest request;

    @Override
    public User getLoggedInUser() {

        String userId = request.getHeader("X-User-Id");

        if (userId == null || userId.isBlank()) {

            throw new ResponseStatusException(
                HttpStatus.UNAUTHORIZED,
                "User ID is required"
            );
        }

        Long id;

        try {

            id = Long.parseLong(userId);

        } catch (NumberFormatException e) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Invalid user ID"
            );
        }

        return userRepository.findById(id)
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "User not found"
                    )
                );
    }
}