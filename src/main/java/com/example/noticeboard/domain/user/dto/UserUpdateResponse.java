package com.example.noticeboard.domain.user.dto;

import com.example.noticeboard.domain.user.entity.User;

import java.time.LocalDate;

public record UserUpdateResponse(
        String nickname,
        LocalDate updatedDate
) {
    public UserUpdateResponse(User user) {
        this(user.getNickname(), user.getUpdatedDate());
    }
}

