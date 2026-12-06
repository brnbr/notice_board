package com.example.noticeboard.domain.post.presentaion.dto;

import com.example.noticeboard.domain.post.domain.Post;

import java.time.LocalDate;

public record PostFindResponse(
        String title,
        String content,
        String author,
        LocalDate createdDate
) {
    public static PostFindResponse from(Post post) {
        return new PostFindResponse(
                post.getTitle(),
                post.getContent(),
                post.getNickname(),
                post.getCreatedDate()
        );
    }
}
