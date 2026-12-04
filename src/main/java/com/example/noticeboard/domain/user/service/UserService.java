package com.example.noticeboard.domain.user.service;

import com.example.noticeboard.domain.user.dto.UserFindResponse;
import com.example.noticeboard.domain.user.dto.UserUpdateResponse;
import com.example.noticeboard.domain.user.entity.User;
import com.example.noticeboard.domain.user.exception.UserErrorCode;
import com.example.noticeboard.domain.user.repository.UserRepostiroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;

@Service
public class UserService {

    private final UserRepostiroy userRepostiroy;

    public UserService(UserRepostiroy userRepostiroy) {
        this.userRepostiroy = userRepostiroy;
    }

    //회원 가입


    //로그인


    //회원 탈퇴
    @Transactional
    public void wirthdraw(Long userId, String email, String password) {
        User user = userRepostiroy.findById(userId)
                .orElseThrow(UserErrorCode.USER_NOT_FOUND::toException);
    }  //탈퇴 성공 메시지 추가

    //사용자 조회
    @Transactional(readOnly = true)
    public UserFindResponse getUser(String nickname) {
        User user = userRepostiroy.findByNickname(nickname)
                                .orElseThrow(UserErrorCode.USER_NOT_FOUND::toException);
        return null;
    }

    //사용자 정보 수정
    @Transactional
    public UserUpdateResponse updateUser(String nickname) {
        User user = userRepostiroy.findByNickname(nickname)
                .orElseThrow(UserErrorCode.USER_NOT_FOUND::toException);
        return null;
    }

}
