package com.example.noticeboard.domain.post.presentaion.dto;

public record PostUpdateRequest(
        String title,
        String content,
        String password
) { }
