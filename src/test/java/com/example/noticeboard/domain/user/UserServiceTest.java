package com.example.noticeboard.domain.user;

import com.example.noticeboard.domain.user.application.UserService;
import com.example.noticeboard.domain.user.application.dto.UserCreateDto;
import com.example.noticeboard.domain.user.application.dto.UserDto;
import com.example.noticeboard.domain.user.domain.UserRepository;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

public class UserServiceTest {

    //주입 될 mock 객체
    @Mock   //가짜로 만들 대상
    private UserRepository repository;  //service 로직 돌리려면 repostiory 필요

    //mock을 생성하고 주입
    @InjectMocks    //service 메서드를 테스트 해야하니 가짜 repo를 넣어줌
    private UserService sut;  //테스트 대상

    //테스트 할
    @Test
    void signup_success() {
        when(repository.existsByEmail(any())).thenReturn(null);

        UserCreateDto dto = new UserCreateDto(  //요청값 생성
                "test@test.com",
                "pass1234"
        );

        UserDto createdDto = sut.signup(dto);  //진짜 signup 메서드 실행

    }
}
