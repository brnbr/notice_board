package com.example.noticeboard.domain.post.presentaion.dto;

import com.example.noticeboard.domain.post.domain.Post;

import java.time.LocalDate;

public record PostUpdateResponse(
        String title,
        String content,
        String postWriter,
        LocalDate updateDate
) {
    public static PostUpdateResponse from(Post post) {
        return new PostUpdateResponse(
                post.getTitle(),
                post.getContent(),
                post.getNickname(),
                post.getUpdatedDate()
        );
    }
}
