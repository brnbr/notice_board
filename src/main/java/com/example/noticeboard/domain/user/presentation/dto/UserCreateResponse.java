package com.example.noticeboard.domain.user.presentation.dto;

import com.example.noticeboard.domain.user.domain.User;

import java.time.LocalDate;

public record UserCreateResponse(
        String email,
        LocalDate createdDate
) {
    public static UserCreateResponse from(User user) {
        return new UserCreateResponse(
                user.getEmail(),
                user.getCreatedDate()
        );
    }
}
