package com.example.noticeboard.domain.post.domain;

import java.util.Optional;

public interface PostRepository {

    Post save(Post post);

    Optional<Post> findByTitle(String title);

    void delete(Post post);
}
