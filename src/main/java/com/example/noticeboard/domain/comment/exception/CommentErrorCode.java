package com.example.noticeboard.domain.comment.exception;

import com.example.noticeboard.global.common.exception.ErrorCode;
import org.springframework.http.HttpStatus;

public enum CommentErrorCode implements ErrorCode {

    //204
    THTERES_NO_COMMENT(HttpStatus.NO_CONTENT, "댓글이 없습니다."),

    //400
    EMPTY_COMMENT(HttpStatus.NOT_FOUND, "댓글을 작성하세요"),

    //403
    FORBIDDEN_ACCESS(HttpStatus.FORBIDDEN, "해당 게시물에 권한이 없습니다."),

    //404
    COMMENT_NOT_FOUND(HttpStatus.NOT_FOUND, "일치하는 댓글이 없습니다.")
    ;

    private final HttpStatus status;
    private final String message;

    CommentErrorCode(HttpStatus status, String message) {
        this.status = status;
        this.message = message;
    }

    public CommentException toException() {
        return new CommentException(this);
    }

    @Override
    public String getName() {
        return "";
    }

    @Override
    public HttpStatus getHttpStatus() {
        return null;
    }

    @Override
    public String getMessage() {
        return "";
    }
}
