
package com.project.dto.request;

import com.project.entities.UserRole;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UserRegistrationRequest(

    @NotBlank
    String fullName,

    @NotBlank
    @Email
    String email,

    @NotBlank
    @Size(min = 8)
    String password,

    @NotNull
    UserRole role,

    String phone,
    String organization,
    String location

) {}
