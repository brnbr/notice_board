package com.example.noticeboard.domain.user.controller;

import com.example.noticeboard.domain.user.dto.*;
import com.example.noticeboard.domain.user.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    //회원 가입

    //로그인

    //회원 탈퇴
    @DeleteMapping("/users/{user-id}")
    public ResponseEntity<Void> withdraw(
            @PathVariable Long userId,
            @Valid @RequestParam UserDeleteRequest request,
            @PathVariable("user-id") String parameter) {
        userService.wirthdraw(request.email(), request.passord());
        return ResponseEntity.noContent().build();  //회원 탈퇴 되었습니다. 메시지로 변경
    }

    //사용자 조회
    @GetMapping("/users/{nickname}")
    public ResponseEntity<UserFindResponse> getUser(
            @PathVariable String nickname,
           @Valid @RequestParam UserFindRequest request)
    {
        UserFindResponse response = userService.getUser(nickname);
        return ResponseEntity.ok(response);
    }

    //사용자 정보 수정
    @PutMapping("/users/{nickname}")
    public ResponseEntity<UserUpdateResponse> userUpdate(
            @PathVariable String nickname,
            @Valid UserUpdateRequest request)
    {
        UserUpdateResponse response = userService.updateUser(nickname);
        return ResponseEntity.ok(response);
    }
}
