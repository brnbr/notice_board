package com.example.noticeboard.domain.user.domain;

import java.time.LocalDate;

public class User {

    private final Long id;
    private final String email;
    private String password;
    private final LocalDate createdDate;

    public User(Long id, String email, String password, LocalDate createdDate) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.createdDate = createdDate;
    }

    //사용자 등록
    public static User register(String email, String password) {
        return new User(
                null,
                email,
                password,
                null
        );
    }

    //비밀번호 확인
    public boolean isPasswordCorrect(String password) {
        if (password.equals(this.password)) {
            return true;
        }else
            return false;
    }

    //비밀번호 변경
    public void updatePassword(String password) {
        this.password = password;
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }
}