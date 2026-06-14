package com.product.internalapi.controller;

import com.product.exception.CoreException;
import com.product.internalapi.dto.response.ErrorResponse;
import com.product.internalapi.security.InternalApiAuthException;
import com.product.type.CoreErrorType;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import java.time.LocalDateTime;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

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
        IllegalArgumentException.class,
        MethodArgumentTypeMismatchException.class,
        HttpMessageNotReadableException.class
    })
    public ResponseEntity<ErrorResponse> handleBadRequest(Exception exception) {
        return ResponseEntity
            .badRequest()
            .body(new ErrorResponse(
                "BAD_REQUEST",
                badRequestMessage(exception),
                LocalDateTime.now()
            ));
    }

    private String badRequestMessage(Exception exception) {
        if (exception instanceof MethodArgumentNotValidException validationException) {
            return fieldErrorMessage(validationException);
        }

        if (exception instanceof ConstraintViolationException constraintViolationException) {
            return constraintViolationMessage(constraintViolationException);
        }

        if (exception instanceof MethodArgumentTypeMismatchException) {
            return "요청 파라미터 형식이 올바르지 않습니다.";
        }

        if (exception instanceof HttpMessageNotReadableException) {
            return "요청 본문 형식이 올바르지 않습니다.";
        }

        if (exception.getMessage() != null && !exception.getMessage().isBlank()) {
            return exception.getMessage();
        }

        return "요청 값이 올바르지 않습니다.";
    }

    private String fieldErrorMessage(MethodArgumentNotValidException exception) {
        for (FieldError fieldError : exception.getBindingResult().getFieldErrors()) {
            if (fieldError.getDefaultMessage() != null) {
                return fieldError.getDefaultMessage();
            }
        }

        return "요청 값이 올바르지 않습니다.";
    }

    private String constraintViolationMessage(ConstraintViolationException exception) {
        for (ConstraintViolation<?> violation : exception.getConstraintViolations()) {
            return violation.getMessage();
        }

        return "요청 값이 올바르지 않습니다.";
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
