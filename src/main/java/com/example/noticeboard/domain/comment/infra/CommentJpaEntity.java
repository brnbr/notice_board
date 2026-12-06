package com.example.noticeboard.domain.comment.infra;

import com.example.noticeboard.domain.post.infra.PostJpaEntity;
import com.example.noticeboard.domain.user.infra.UserJpaEntity;
import com.example.noticeboard.global.common.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;

import javax.xml.stream.events.Comment;

@Entity
@Table(name = "comments")
public class CommentJpaEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @Size(min = 1)
    private String comment;

    @Column(nullable = false)
    @Size(min = 2, max = 10)
    private String commentWriter;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "post_id")
    private PostJpaEntity post;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private UserJpaEntity user;

    protected CommentJpaEntity() { }

    public static CommentJpaEntity from(Comment comment, PostJpaEntity post, UserJpaEntity user) {
        CommentJpaEntity entity = new CommentJpaEntity();
        entity.id = comment.getId();
        entity.comment = comment.getComment;
        entity.commentWriter = comment.getCommentWriter();
        entity.post = post;
        entity.user = user;
        return entity;
    }

    public Comment toModel() {
        return new Comment(id, comment, commentWriter, )
    }
}
