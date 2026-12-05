package com.example.noticeboard.domain.user.presentation.dto;

import com.example.noticeboard.domain.user.domain.User;

import java.time.LocalDate;

public record UserFindResponse(
        String nickname,
        LocalDate signUpDate
) {
    public static UserFindResponse from(User user) {
        return new UserFindResponse(
                user.getNickname(),
                user.getCreatedDate()
        );
    }
}
