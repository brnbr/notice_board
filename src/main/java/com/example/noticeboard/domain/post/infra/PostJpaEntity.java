package com.example.noticeboard.domain.post.infra;

import com.example.noticeboard.domain.post.domain.Post;
import com.example.noticeboard.domain.user.infra.UserJpaEntity;
import com.example.noticeboard.global.common.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "posts")
public class PostJpaEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @Size(min = 1, max = 50)
    private String title;

    @Column(nullable = false)
    @Size(min = 1)
    private String content;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id") //fk
    private UserJpaEntity user;

    protected PostJpaEntity() { }

    public static PostJpaEntity from(Post post, UserJpaEntity user) {
        PostJpaEntity entity = new PostJpaEntity();
        entity.id = post.getId();
        entity.title = post.getTitle();
        entity.content = post.getContent();
        entity.user = user;
        return entity;
    }

    public Post toModel() {
        return new Post(id, title, content, user.getId(), user.getNickname(), getCreatedDate(), getUpdatedDate());
    }
}
