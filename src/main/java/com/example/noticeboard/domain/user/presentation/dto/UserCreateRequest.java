package com.example.noticeboard.domain.user.presentation.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserCreateRequest(

        @NotBlank
        @Size(min = 2, max = 10)
        String nickname,

        @NotBlank
        @Email
        String email,

        @NotBlank
        @Size(min = 8, max = 15)
        String password
) { }
