package com.example.noticeboard.domain.user.application.dto;

import com.example.noticeboard.domain.user.domain.User;

import java.time.LocalDate;

//서비스 -> 컨트롤러로 보낼 내용
public record UserDto(
        String email,
        LocalDate createdDate
) {
    public static UserDto from(User user) {
        return new UserDto(
                user.getEmail(),
                user.getCreatedDate()
        );
    }
}
