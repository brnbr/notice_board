package com.example.noticeboard.domain.post.presentaion.dto;

import com.example.noticeboard.domain.post.domain.Post;

import java.time.LocalDate;

public record PostCreateResponse(
        String title,
        String content,
        String nickname,
        LocalDate createDate
) {
    public static PostCreateResponse from(Post post) {
        return new PostCreateResponse(
                post.getTitle(),
                post.getContent(),
                post.getNickname(),
                post.getCreatedDate()
        );
    }
}
