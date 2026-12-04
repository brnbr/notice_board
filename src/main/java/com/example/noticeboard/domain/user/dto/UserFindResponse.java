package com.example.noticeboard.domain.user.dto;

public record UserFindResponse<String>(
        String nickname,
        String email,
        String SingUpDate
) {

}
