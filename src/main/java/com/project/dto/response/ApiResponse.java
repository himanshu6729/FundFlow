package com.project.dto.response;

import java.time.LocalDateTime;

public record ApiResponse(

    String message,

    LocalDateTime timestamp

) {

    public ApiResponse(String message) {
        this(message, LocalDateTime.now());
    }
}