package com.example.noticeboard.domain.comment.presentation.dto;

public record CommentCreateRequest(
        String comment,
        String commentWriter
) {
}
