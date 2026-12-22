package com.example.noticeboard.domain.user.domain;

import java.util.Optional;

public interface UserRepository {

    User save(User user);

    Optional<User> findByEmail(String email);

    void delete(User user);
}
