package com.example.noticeboard.domain.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

//record는 불변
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
