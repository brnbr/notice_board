package com.example.noticeboard.domain.user.domain;

import java.util.Optional;

public interface UserRepository {

    boolean existsByEmail(String email);

    boolean existsByNickname(String nickname);

    User save(User user);

    void delete(User user);

    Optional<User> findByNickname(String nickname);

    Optional<User> findByEmail(String email);
}
