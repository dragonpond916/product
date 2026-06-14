package com.product.internalapi.controller;

import com.product.exception.CoreException;
import com.product.internalapi.dto.response.ErrorResponse;
import com.product.internalapi.security.InternalApiAuthException;
import com.product.type.CoreErrorType;
import jakarta.validation.ConstraintViolationException;
import java.time.LocalDateTime;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class InternalApiExceptionHandler {

    @ExceptionHandler(InternalApiAuthException.class)
    public ResponseEntity<ErrorResponse> handleAuthException(InternalApiAuthException exception) {
        return ResponseEntity
            .status(exception.status())
            .body(new ErrorResponse(
                exception.code(),
                exception.getMessage(),
                LocalDateTime.now()
            ));
    }

    @ExceptionHandler(CoreException.class)
    public ResponseEntity<ErrorResponse> handleCoreException(CoreException exception) {
        return ResponseEntity
            .status(statusOf(exception.errorType()))
            .body(new ErrorResponse(
                exception.errorType().name(),
                exception.getMessage(),
                LocalDateTime.now()
            ));
    }

    @ExceptionHandler({
        MethodArgumentNotValidException.class,
        ConstraintViolationException.class,
        IllegalArgumentException.class
    })
    public ResponseEntity<ErrorResponse> handleBadRequest(Exception exception) {
        return ResponseEntity
            .badRequest()
            .body(new ErrorResponse(
                "BAD_REQUEST",
                exception.getMessage(),
                LocalDateTime.now()
            ));
    }

    private HttpStatus statusOf(CoreErrorType errorType) {
        return switch (errorType) {
            case MEMBER_NOT_FOUND,
                REFRESH_TOKEN_NOT_FOUND,
                CREDIT_REPORT_NOT_FOUND -> HttpStatus.NOT_FOUND;
            case PASSWORD_MISMATCH,
                REFRESH_TOKEN_UNUSABLE -> HttpStatus.UNAUTHORIZED;
            case FORBIDDEN_TOKEN_ACCESS -> HttpStatus.FORBIDDEN;
            case DUPLICATED_EMAIL,
                MEMBER_ID_REQUIRED -> HttpStatus.BAD_REQUEST;
        };
    }
}
