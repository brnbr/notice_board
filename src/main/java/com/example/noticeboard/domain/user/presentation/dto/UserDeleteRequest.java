package com.example.noticeboard.domain.user.presentation.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserDeleteRequest(
        @NotBlank
        @Email
        String email,

        @NotBlank
        @Size(min = 8, max = 15)
        String password
) {
}
