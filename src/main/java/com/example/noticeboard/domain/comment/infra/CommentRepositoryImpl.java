package com.example.noticeboard.domain.comment.infra;

import com.example.noticeboard.domain.post.infra.PostJpaRepository;
import com.example.noticeboard.domain.user.infra.UserJpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public class CommentRepositoryImpl {
    private final CommentJpaRepository commentJpaRepository;
    private final PostJpaRepository postJpaRepository;
    private final UserJpaRepository userJpaRepository;

    public CommentRepositoryImpl(CommentJpaRepository commentJpaRepository, PostJpaRepository postJpaRepository, UserJpaRepository userJpaRepository) {
        this.commentJpaRepository = commentJpaRepository;
        this.postJpaRepository = postJpaRepository;
        this.userJpaRepository = userJpaRepository;
    }
}
