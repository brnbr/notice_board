package com.example.noticeboard.domain.post.presentaion.dto;

public record PostCreateRequest(
        String title,
        String content,
        String email
) { }
