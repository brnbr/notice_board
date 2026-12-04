package com.example.noticeboard.domain.user.dto;

import com.example.noticeboard.domain.user.entity.User;

import java.time.LocalDate;

public record UserCreateResponse(
        String nickname,
        String email,
        LocalDate registerDate
) {
    public UserCreateResponse(User user) {
        this(user.getNickname(), user.getEmail(), user.getCreatedDate());
    }
}
