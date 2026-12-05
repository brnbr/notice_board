package com.example.noticeboard.domain.user.infra;

import com.example.noticeboard.domain.user.domain.User;
import com.example.noticeboard.domain.user.domain.UserRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UserRepositoryImpl implements UserRepository {

    //Repository의 구현체를 두고, 구현체가 JpaRepository를 이용해 도메인을 불러오게 만듦
    private final UserJpaRepository userJpaRepository;

    public UserRepositoryImpl(UserJpaRepository userJpaRepository) {
        this.userJpaRepository = userJpaRepository;
    }

    @Override
    public boolean existsByEmail(String email) {
        return userJpaRepository.existsByEmail(email);
    }

    @Override
    public boolean existsByNickname(String nickname) {
        return userJpaRepository.existsByNickname(nickname);
    }

    @Override
    public User save(User user) {  //그냥 save쓰면 updateDate가 반영 안됨
        UserJpaEntity saved = userJpaRepository.saveAndFlush(UserJpaEntity.from(user));
        return saved.toModel();
    }

    @Override
    public Optional<User> findByNickname(String nickname) {
        return userJpaRepository.findByNickname(nickname).map(UserJpaEntity::toModel);
    }

    @Override
    public void delete(User user) {
        userJpaRepository.deleteById(user.getId());
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return userJpaRepository.findByEmail(email).map(UserJpaEntity::toModel);
    }
}
