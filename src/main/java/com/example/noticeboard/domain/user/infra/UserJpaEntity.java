package com.example.noticeboard.domain.user.infra;

import com.example.noticeboard.domain.user.domain.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;

@Entity
@Table(name = "users")
@EntityListeners(AuditingEntityListener.class)
public class UserJpaEntity {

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

    @Column(updatable = false)
    @CreatedDate
    private LocalDate createdDate;

    @Column
    @LastModifiedDate
    private LocalDate updatedDate;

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
        return new User(id, nickname, email, password, createdDate, updatedDate);
    }
}
