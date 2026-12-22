package com.example.noticeboard.domain.user.presentation.dto;

public record UserUpdateRequest(
        String email,
        String password,
        String newPassword
) {
}
