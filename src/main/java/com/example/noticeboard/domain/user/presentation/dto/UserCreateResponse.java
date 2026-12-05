package com.example.noticeboard.domain.user.presentation.dto;

import com.example.noticeboard.domain.user.domain.User;

import java.time.LocalDate;

public record UserCreateResponse(
        String nickname,
        String email,
        LocalDate createdDate
) {
    public static UserCreateResponse from(User user) {
        return new UserCreateResponse(
                user.getNickname(),
                user.getEmail(),
                user.getCreatedDate()
        );
    }
}
