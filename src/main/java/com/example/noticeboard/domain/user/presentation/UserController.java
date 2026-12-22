package com.example.noticeboard.domain.user.presentation;

import com.example.noticeboard.domain.user.application.UserService;
import com.example.noticeboard.domain.user.application.dto.UserCreateDto;
import com.example.noticeboard.domain.user.application.dto.UserDeleteDto;
import com.example.noticeboard.domain.user.application.dto.UserDto;
import com.example.noticeboard.domain.user.application.dto.UserUpdateDto;
import com.example.noticeboard.domain.user.presentation.dto.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    //사용자 등록
    @PostMapping("/users")
    public ResponseEntity<UserCreateResponse> register(@RequestBody UserCreateRequest request) {
        //받은 요청을 서비스로 보냄
        UserDto dto = userService.signup(
                new UserCreateDto(
                        request.email(),
                        request.password()
                )
        );

        //서비스가 처리한 결과를 받아옴
        UserCreateResponse response = new UserCreateResponse(
                dto.email(),
                dto.createdDate()
        );

        return ResponseEntity.ok(response);
    }

    //사용자 조회
    @GetMapping("/users/{email}")
    public ResponseEntity<UserFindResponse> getUser(@PathVariable String email) {
        UserDto dto = userService.findUser(email);
        UserFindResponse response = new UserFindResponse(
                dto.email(),
                dto.createdDate()
        );
        return ResponseEntity.ok(response);
    }

    //회원 정보 수정
    @PutMapping("/users/{email}/edit")
    public ResponseEntity<String> editUser(@RequestBody UserUpdateRequest request){
        userService.updateUser(
                new UserUpdateDto(
                        request.email(),
                        request.password(),
                        request.newPassword()
                )
        );

        return ResponseEntity.ok("비밀번호가 변경되었습니다.");
    }

    //회원 탈퇴
    @DeleteMapping("/users/{email}/delete")
    public ResponseEntity<String> withdraw(@RequestBody UserDeleteRequest request) {
        userService.withdraw(
                new UserDeleteDto(
                        request.email(),
                        request.password()
                )
        );
        return ResponseEntity.ok("회원탈퇴 되었습니다.");
    }
}
