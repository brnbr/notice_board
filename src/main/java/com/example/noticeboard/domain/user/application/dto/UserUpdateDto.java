package com.example.noticeboard.domain.user.application.dto;

public record UserUpdateDto(
        String email,
        String password,
        String newPassword
) {
}
