package com.example.noticeboard.domain.user.domain;


public class User {

    private final Long id;
    private final String nickname;
    private final String email;
    private final String password;

    public User(Long id, String nickname, String email, String password) {
        this.id = id;
        this.nickname = nickname;
        this.email = email;
        this.password = password;
    }

    public static User register(String nickname, String email, String password) {
        return new User(null, nickname, email, password);
    }

    public Long getId() {
        return id;
    }

    public String getNickname() {
        return nickname;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}