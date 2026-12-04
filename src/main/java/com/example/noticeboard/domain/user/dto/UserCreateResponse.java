package com.example.noticeboard.domain.user.dto;

import java.util.Date;

public record UserCreateResponse(
        String nickname,
        String email,
        Date registerDate
) {
    public UserCreateResponse(String email, Date registerDate) {
        this("", email, registerDate);
    }
}
