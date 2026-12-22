package com.example.noticeboard.domain.post.application.dto;

import com.example.noticeboard.domain.post.domain.Post;

import java.time.LocalDate;

public record PostDto(
        String title,
        String content,
        String email,
        LocalDate createdDate,
        LocalDate updatedDate
) {
    public static PostDto from(Post post) {
        return new PostDto(
                post.getTitle(),
                post.getContent(),
                post.getEmail(),
                post.getCreatedDate(),
                post.getUpdatedDate()
        );
    }
}
