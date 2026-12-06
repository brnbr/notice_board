package com.example.noticeboard.domain.comment.domain;

import java.time.LocalDate;

public class Comment {

    private final Long id;
    private String title;
    private String nickname;
    private String comment;
    private final String commentWriter;
    private final LocalDate createdDate;
    private final LocalDate updatedDate;

    public Comment(Long id, String title, String nickname, String comment, String commentWriter, LocalDate createdDate, LocalDate updatedDate) {
        this.id = id;
        this.title = title;
        this.nickname = nickname;
        this.comment = comment;
        this.commentWriter = commentWriter;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }

    //댓글 등록
    public static Comment create(String title, String nickname, String comment, String commentWriter) {
        return new Comment(null, title, nickname, comment, commentWriter, null, null);
    }

    //댓글 수정
    public void update(String content) {
        this.comment = comment;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getNickname() {
        return nickname;
    }

    public String getComment() {
        return comment;
    }

    public String getCommentWriter() {
        return commentWriter;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public LocalDate getUpdatedDate() {
        return updatedDate;
    }
}
