package com.example.noticeboard.domain.comment.presentation.dto;

import com.example.noticeboard.domain.comment.domain.Comment;

import java.time.LocalDate;

public record CommentGetReseponse(
        String title,
        String content,
        String postWriter,
        String comment,
        String commentWriter,
        LocalDate postCreatedDate,
        LocalDate commentCreateDate
) {
    public static CommentGetReseponse from(Comment comment) {
        return new CommentGetReseponse(
                comment.getTitle(),
                comment.getContent(),
                comment.getNickname(),
                comment.getComment(),
                comment.getCommentWriter(),
                comment.getCreatedDate(),
                comment.getCreatedDate()
        );
    }
}
