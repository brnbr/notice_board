package com.example.noticeboard.domain.post.exception;

import com.example.noticeboard.global.common.exception.ErrorCode;
import com.example.noticeboard.global.common.exception.ServiceException;
import org.springframework.http.HttpStatus;

public enum PostErrorCode implements ErrorCode {

    //204
    THRERES_NO_POSTS(HttpStatus.NO_CONTENT, "게시물이 없습니다."),

    //400
    EMPTY_TITLE(HttpStatus.BAD_REQUEST, "제목을 입력하세요"),
    EMPTY_CONTENT(HttpStatus.BAD_REQUEST, "본문을 입력하세요"),

    //403
    FORBIDDEN_ACCESS(HttpStatus.FORBIDDEN, "게시물 작성자가 아닙니다."),

    //404
    POST_NOT_FOUND(HttpStatus.NOT_FOUND, "일치하는 게시물이 없습니다.")
    ;

    private final HttpStatus status;
    private final String message;

    PostErrorCode(HttpStatus status, String message) {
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
