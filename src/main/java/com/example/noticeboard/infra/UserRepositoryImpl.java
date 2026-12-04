package com.example.noticeboard.infra;

import com.example.noticeboard.domain.user.repository.UserRepostiroy;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepositoryImpl implements UserRepostiroy {
    //Repository의 구현체를 두고, 구현체가 JpaRepository를 이용해 도메인을 불러오게 만듦
    //의존성 역전으로 Jap의 의존성 낮춤!
    private final UserJpaReposiroty userJpaReposiroty;

    public UserRepositoryImpl(UserJpaReposiroty userJpaReposiroty) {
        this.userJpaReposiroty = userJpaReposiroty;
    }
}
