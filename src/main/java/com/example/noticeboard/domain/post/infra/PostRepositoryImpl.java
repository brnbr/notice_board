package com.example.noticeboard.domain.post.infra;

import com.example.noticeboard.domain.post.domain.Post;
import com.example.noticeboard.domain.post.domain.PostRepository;
import com.example.noticeboard.domain.user.infra.UserJpaEntity;
import com.example.noticeboard.domain.user.infra.UserJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class PostRepositoryImpl implements PostRepository {
    private final PostJpaRepository postJpaRepository;
    private final UserJpaRepository userJpaRepository;

    public PostRepositoryImpl(PostJpaRepository postJpaRepository, UserJpaRepository userJpaRepository) {
        this.postJpaRepository = postJpaRepository;
        this.userJpaRepository = userJpaRepository;
    }

    @Override
    public Post save(Post post) {
        UserJpaEntity user = userJpaRepository.getReferenceById(post.getUserId());
        return postJpaRepository.saveAndFlush(PostJpaEntity.from(post, user)).toModel();
    }

    @Override
    public Optional<Post> findByTitle(String title) {
        return postJpaRepository.findByTitle(title).map(PostJpaEntity::toModel);
    }

    @Override
    public void delete(Post post) {
        postJpaRepository.deleteById(post.getId());
    }
}
