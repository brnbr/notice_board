package com.example.noticeboard.domain.user.presentation.dto;

import com.example.noticeboard.domain.user.domain.User;

import java.time.LocalDate;

public record UserUpdateResponse(
        String nickname,
        LocalDate updatedDate
) {
    public static UserUpdateResponse from(User user) {
        return new UserUpdateResponse(
                user.getNickname(),
                user.getUpdatedDate()
        );
    }
}

