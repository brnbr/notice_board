package com.example.noticeboard.domain.user.infra;

import com.example.noticeboard.domain.user.domain.User;
import com.example.noticeboard.global.common.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "users")
public class UserJpaEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    @Size(min = 2, max = 10)
    private String nickname;

    @Column(nullable = false, unique = true)
    @Email
    private String email;

    @Column(nullable = false)
    @Size(min = 8, max = 15)
    private String password;

    protected UserJpaEntity() {}

    public static UserJpaEntity from(User user) {
        UserJpaEntity entity = new UserJpaEntity();
        entity.id = user.getId();
        entity.nickname = user.getNickname();
        entity.email = user.getEmail();
        entity.password = user.getPassword();
        return entity;
    }

    public User toModel() {
        return new User(id, nickname, email, password, getCreatedDate(), getUpdatedDate());
    }

    public Long getId() {
        return id;
    }

    public String getNickname() {
        return nickname;
    }
}
