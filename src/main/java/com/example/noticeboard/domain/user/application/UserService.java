package com.example.noticeboard.domain.user.application;

import com.example.noticeboard.domain.user.domain.User;
import com.example.noticeboard.domain.user.domain.UserRepository;
import com.example.noticeboard.domain.user.exception.UserErrorCode;
import com.example.noticeboard.domain.user.presentation.dto.*;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    //회원 가입
    @Transactional
    public UserCreateResponse signup(UserCreateRequest request) {
        //중복 확인
        validateEmailNotDuplicated(request.email());
        validateNicknameNotDuplicated(request.nickname());

        User user = User.register(
                request.nickname(),
                request.email(),
                request.password()
        );
        User saved = userRepository.save(user);

        return UserCreateResponse.from(saved);
    }

    //회원 조회
    @Transactional(readOnly = true)
    public UserFindResponse findUser(String nickname) {
        //존재 확인
        User user = userRepository.findByNickname(nickname)
                .orElseThrow(UserErrorCode.USER_NOT_FOUND::toException);
        return UserFindResponse.from(user);
    }

    //회원 정보 수정
    @Transactional
    public UserUpdateResponse updateUser(String nickname, UserUpdateRequest request) {
        //존재 확인
        User user = userRepository.findByNickname(nickname)
                .orElseThrow(UserErrorCode.USER_NOT_FOUND::toException);

        //비밀번호 확인
        validatePassword(user, request.password());

        String newNickname = request.nickname();

        //새 닉네임 중복 확인
        if (!newNickname.equals(user.getNickname())) {
            validateNicknameNotDuplicated(newNickname);
        }

        user.update(newNickname);

        User updated = userRepository.save(user);

        return UserUpdateResponse.from(updated);
    }


    //회원 탈퇴
    @Transactional
    public void withdraw(@Valid UserDeleteRequest request) {
        //존재 확인
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(UserErrorCode.USER_NOT_FOUND::toException);

        validatePassword(user, request.password());
        userRepository.delete(user);
    }

    //비밀번호 확인
    private void validatePassword(User user, String inputPassword) {
        if (!user.matchPassword(inputPassword)) {
            throw  UserErrorCode.WRONG_PASSWORD.toException();
        }
    }

    //이메일 중복 확인
    private void validateEmailNotDuplicated(String email) {
        if (userRepository.existsByEmail(email)) {
            throw UserErrorCode.DUPLICATED_EMAIL.toException();
        }
    }

    //닉네임 중복 확인
    private void validateNicknameNotDuplicated(String nickname) {
        if (userRepository.existsByNickname(nickname)) {
            throw UserErrorCode.DUPLICATED_NICKNAME.toException();
        }
    }
}
