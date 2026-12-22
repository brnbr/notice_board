package com.example.noticeboard.domain.post.infra;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PostJpaRepository extends JpaRepository<PostJpaEntity, Long> {

    Optional<PostJpaEntity> findByTitle(String title);
}
