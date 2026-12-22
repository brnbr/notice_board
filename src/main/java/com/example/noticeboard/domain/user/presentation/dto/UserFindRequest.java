package com.example.noticeboard.domain.user.presentation.dto;

import jakarta.validation.constraints.Email;

public record UserFindRequest(
        @Email
        String email
) { }
