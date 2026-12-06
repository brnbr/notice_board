package com.example.noticeboard.domain.comment.presentation.dto;

import com.example.noticeboard.domain.comment.domain.Comment;

import java.time.LocalDate;

public record CommentCreateResponse(
        String comment,
        String commentWriter,
        LocalDate createdDate
) {
    public static CommentCreateResponse from(Comment comment) {
        return new CommentCreateResponse(
                comment.getComment(),
                comment.getCommentWriter(),
                comment.getCreatedDate()
        );
    }
}
