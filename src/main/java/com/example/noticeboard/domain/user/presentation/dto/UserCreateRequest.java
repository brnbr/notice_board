package com.example.noticeboard.domain.user.presentation.dto;

public record UserCreateRequest(
        String email,
        String password
) { }
