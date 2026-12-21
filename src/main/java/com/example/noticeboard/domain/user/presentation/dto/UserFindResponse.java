package com.example.noticeboard.domain.user.presentation.dto;

import com.example.noticeboard.domain.user.domain.User;

import java.time.LocalDate;

public record UserFindResponse(
        String email,
        LocalDate createdDate
) {
    public static UserFindResponse from(User user) {
        return new UserFindResponse(
                user.getEmail(),
                user.getCreatedDate()
        );
    }
}
