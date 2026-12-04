package com.example.noticeboard.infra;

import com.example.noticeboard.domain.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserJpaReposiroty extends JpaRepository<User, Long> {
}
