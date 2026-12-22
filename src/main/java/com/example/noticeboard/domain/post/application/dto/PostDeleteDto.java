package com.example.noticeboard.domain.post.application.dto;

public record PostDeleteDto(
        String title,
        String email,
        String password
) {
}
