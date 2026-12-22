package com.example.noticeboard.domain.post.application.dto;

import java.time.LocalDate;

public record PostCreateDto(
        String title,
        String content,
        String email
) {
}
