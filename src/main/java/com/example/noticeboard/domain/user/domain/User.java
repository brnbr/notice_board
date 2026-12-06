package com.example.noticeboard.domain.user.domain;

import com.example.noticeboard.domain.user.exception.UserErrorCode;

import java.time.LocalDate;

public class User {

    private final Long id;
    private String nickname;
    private final String email;
    private final String password;
    private final LocalDate createdDate;
    private final LocalDate updatedDate;

    public User(Long id, String nickname, String email, String password, LocalDate createdDate, LocalDate updatedDate) {
        this.id = id;
        this.nickname = nickname;
        this.email = email;
        this.password = password;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }

    //사용자 등록
    public static User register(String nickname, String email, String password) {
        return new User(null, nickname, email, password, null, null);
    }

    //정보 업데이트
    public void update(String nickname) {
        this.nickname = nickname;
    }

    //비밀번호 확인
    public void validatePassword(String inputPassword) {
        if (!this.password.equals(inputPassword)) {
            throw  UserErrorCode.WRONG_PASSWORD.toException();
        }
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

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public LocalDate getUpdatedDate() {
        return updatedDate;
    }
}