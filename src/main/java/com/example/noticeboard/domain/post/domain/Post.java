package com.example.noticeboard.domain.post.domain;

import java.time.LocalDate;

public class Post {

    private final Long id;
    private String title;
    private String content;
    private final Long userId;
    private final String nickname;
    private final LocalDate createdDate;
    private final LocalDate updatedDate;

    public Post(Long id, String title, String content, Long userId, String nickname, LocalDate createdDate, LocalDate updatedDate) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.userId = userId;
        this.nickname = nickname;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }

    //게시물 등록
    public static Post create(String title, String content, Long userId, String nickname) {
        return new Post(null, title, content, userId, nickname, null, null);
    }

    //게시물 수정
    public void update(String title, String content) {
        this.title = title;
        this.content = content;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public Long getUserId() {
        return userId;
    }

    public String getNickname() {
        return nickname;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public LocalDate getUpdatedDate() {
        return updatedDate;
    }
}
