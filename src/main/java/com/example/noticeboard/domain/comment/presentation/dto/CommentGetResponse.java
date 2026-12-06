package com.example.noticeboard.domain.comment.presentation.dto;

import com.example.noticeboard.domain.comment.domain.Comment;

import java.time.LocalDate;

public record CommentGetResponse(
        String title,
        String content,
        String postWriter,
        LocalDate postCreatedDate,
        String comment,
        String commentWriter,
        LocalDate commentCreatedDate
) {
    public static CommentGetReseponse from(Comment comment) {
        return new CommentGetReseponse(
                comment.getTitle(),
                comment.getContent(),
                comment.getNickname(),
                comment.getCreatedDate(),
                comment.getComment(),
                comment.getCommentWriter(),
                comment.getCreatedDate()
        );
    }
}
