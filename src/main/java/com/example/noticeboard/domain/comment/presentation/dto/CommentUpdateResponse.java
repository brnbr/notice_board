package com.example.noticeboard.domain.comment.presentation.dto;

import com.example.noticeboard.domain.comment.domain.Comment;

import java.time.LocalDate;

public record CommentUpdateResponse(
        String comment,
        LocalDate commentUpdatedDate
) {
    public static CommentUpdateResponse from(Comment comment) {
        return new CommentUpdateResponse(
                comment.getComment(),
                comment.getUpdatedDate()
        );
    }
}
