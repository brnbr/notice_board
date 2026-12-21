package com.example.noticeboard.domain.user.application.dto;

public record UserCreateDto(
        String email,
        String password
) { }
