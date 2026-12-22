package com.example.noticeboard.domain.post.application.dto;

public record PostUpdateDto(
        String title,
        String content,
        String password
) {
}
