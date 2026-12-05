package com.example.noticeboard.domain.user.presentation;

import com.example.noticeboard.domain.user.application.UserService;
import com.example.noticeboard.domain.user.presentation.dto.*;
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
    @PostMapping("/users")
    public ResponseEntity<UserCreateResponse> register(
            @Valid @RequestBody UserCreateRequest request) {
        UserCreateResponse response = userService.signup(request);
        return ResponseEntity.ok(response);
    }

    //회원 조회
    @GetMapping("/users/{nickname}")
    public ResponseEntity<UserFindResponse> getUser(@PathVariable String nickname) {
        UserFindResponse response = userService.findUser(nickname);
        return ResponseEntity.ok(response);
    }

    //회원 정보 수정
    @PutMapping("/users/{nickname}")
    public ResponseEntity<UserUpdateResponse> editUser(
            @PathVariable String nickname,
            @Valid @RequestBody UserUpdateRequest request
    ) {
        UserUpdateResponse response = userService.updateUser(nickname, request);
        return ResponseEntity.ok(response);
    }

    //회원 탈퇴
    @DeleteMapping("/users")
    public ResponseEntity<Void> withdraw(@Valid @RequestBody UserDeleteRequest request) {
        userService.withdraw(request);
        return ResponseEntity.noContent().build();
    }
}
