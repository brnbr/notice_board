package com.example.noticeboard.domain.user.entity;

import com.example.noticeboard.global.common.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

@Entity
@Table
public class User extends BaseEntity {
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

    public User(String nickname, String email, String password) {
        this.nickname = nickname;
        this.email = email;
        this.password = password;
    }

    protected User() { }
}