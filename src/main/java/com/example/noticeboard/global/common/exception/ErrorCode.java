package com.example.noticeboard.global.common.exception;

import org.springframework.http.HttpStatus;

//enum을 묶는 공통 타입
public interface ErrorCode {
    String getName();
    HttpStatus getHttpStatus();
    String getMessage();
}
