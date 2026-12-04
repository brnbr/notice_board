package com.example.noticeboard.domain.user.exception;

import com.example.noticeboard.global.common.exception.ErrorCode;
import com.example.noticeboard.global.common.exception.ServiceException;
import org.springframework.http.HttpStatus;

public enum UserErrorCode implements ErrorCode {

    //404
    USER_NOT_FOUND(HttpStatus.NOT_FOUND, "사용자를 찾을 수 없습니다"),

    //400
    DUPLICATED_EMAIL(HttpStatus.BAD_REQUEST, "중복된 이메일 입니다."),
    DUPLICATED_NICKNAME(HttpStatus.BAD_REQUEST, "중복된 닉네임 입니다."),

    EMPTY_EMAIL(HttpStatus.BAD_REQUEST, "이메일을 입력하세요"),
    EMPTY_NICKNAME(HttpStatus.BAD_REQUEST, "닉네임을 입력하세요"),
    EMPTY_PASSWORD(HttpStatus.BAD_REQUEST, "비밀번호를 입력하세요"),

    WRONG_EMAIL(HttpStatus.BAD_REQUEST, "이메일 주소를 다시 확인하세요."),
    WRONG_PASSWORD(HttpStatus.BAD_REQUEST, "비밀번호가 틀렸습니다."),
    ;

    private final HttpStatus status;
    private final String message;

    UserErrorCode(HttpStatus status, String message) {
        this.status = status;
        this.message = message;
    }

    @Override
    public String getName() {
        return name();
    }

    @Override
    public HttpStatus getHttpStatus() {
        return status;
    }

    @Override
    public String getMessage() {
        return message;
    }

    public ServiceException toException() {
        return new ServiceException(this);  // enum 상수를 받음
    }
}
