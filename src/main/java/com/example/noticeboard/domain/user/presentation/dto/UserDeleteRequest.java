package com.example.noticeboard.domain.user.presentation.dto;

public record UserDeleteRequest(
        String email,
        String password
) {
}
