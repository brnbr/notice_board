package com.example.noticeboard.domain.user.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 10)
    @Size(min = 2, max = 10)
    private String nickname;

    @Column(nullable = false, unique = true)
    @Email
    private String email;

    @Column(nullable = false, length = 15)
    @Size(min = 8, max =15)
    private String password;

    @Column
    private LocalDate date;

    @Column
    private LocalTime time;

    public User(String nickname, String email, String password, LocalDate date, LocalTime time) {
        this.nickname = nickname;
        this.email = email;
        this.password = password;
        this.date = date;
        this.time = time;
    }

    protected User() { }

    public String getNickname() {
        return nickname;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getTime() {
        return time;
    }
}