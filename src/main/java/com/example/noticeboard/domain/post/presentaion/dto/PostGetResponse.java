package com.example.noticeboard.domain.post.presentaion.dto;

import com.example.noticeboard.domain.post.domain.Post;

import java.time.LocalDate;

public record PostGetResponse(
        String title,
        String content,
        String email,
        LocalDate createdDate
) {
    public static PostGetResponse from(Post post) {
        return new PostGetResponse(
                post.getTitle(),
                post.getContent(),
                post.getEmail(),
                post.getCreatedDate()
        );
    }
}
