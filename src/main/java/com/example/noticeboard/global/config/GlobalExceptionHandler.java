package com.example.noticeboard.global.config;

import com.example.noticeboard.global.common.exception.ErrorCode;
import com.example.noticeboard.global.common.exception.ErrorResponse;
import com.example.noticeboard.global.common.exception.ServiceException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ServiceException.class)
    public ResponseEntity<ErrorResponse> handlerServiceException(ServiceException ex) {
        ErrorCode errorCode = ex.getErrorCode();

        ErrorResponse response = new ErrorResponse(errorCode.getName(), errorCode.getMessage());

        return ResponseEntity.status(errorCode.getHttpStatus()).body(response);
    }
}
