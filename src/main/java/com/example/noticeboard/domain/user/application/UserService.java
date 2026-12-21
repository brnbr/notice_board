package com.example.noticeboard.domain.user.application;

import com.example.noticeboard.domain.user.application.dto.UserCreateDto;
import com.example.noticeboard.domain.user.application.dto.UserDeleteDto;
import com.example.noticeboard.domain.user.application.dto.UserDto;
import com.example.noticeboard.domain.user.application.dto.UserUpdateDto;
import com.example.noticeboard.domain.user.domain.User;
import com.example.noticeboard.domain.user.domain.UserRepository;
import com.example.noticeboard.domain.user.exception.UserErrorCode;
import com.example.noticeboard.domain.user.presentation.dto.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    //회원 등록
    @Transactional
    public UserDto signup(UserCreateDto dto) {
        //중복 확인도 해야함
        User user = User.register(
                dto.email(),
                dto.password()
        );

        User saved = userRepository.save(user);
        return UserDto.from(saved);
    }

    //회원 조회
    @Transactional(readOnly = true)
    public UserDto findUser(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(UserErrorCode.USER_NOT_FOUND::toException);

        return UserDto.from(user);
    }

    //회원 정보 수정
    @Transactional
    public void updateUser(UserUpdateDto dto) {
        //존재 확인
        User user = userRepository.findByEmail(dto.email())
                .orElseThrow(UserErrorCode.USER_NOT_FOUND::toException);

        //비밀번호 확인/변경
        if (user.isPasswordCorrect(dto.password())) {
            user.updatePassword(dto.newPassword());
            userRepository.save(user);
        } else
            throw UserErrorCode.WRONG_PASSWORD.toException();

    }

    //회원 탈퇴
    @Transactional
    public void withdraw(UserDeleteDto dto) {
        //존재 확인
        User user = userRepository.findByEmail(dto.email())
                .orElseThrow(UserErrorCode.USER_NOT_FOUND::toException);

        //비밀번호 확인
        if (user.isPasswordCorrect(dto.password())) {
            userRepository.delete(user);
        }else
            throw UserErrorCode.WRONG_PASSWORD.toException();
    }
}
