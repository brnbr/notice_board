package com.example.noticeboard.domain.post.presentaion.dto;

public record PostDeleteRequest(
        String title,
        String email,
        String password
) {
}
