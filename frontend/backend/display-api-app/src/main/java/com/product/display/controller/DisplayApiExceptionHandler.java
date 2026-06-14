package com.product.display.controller;

import com.product.display.dto.response.ErrorResponse;
import com.product.display.exception.DisplayApiPendingException;
import jakarta.validation.ConstraintViolationException;
import java.time.LocalDateTime;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class DisplayApiExceptionHandler {

    @ExceptionHandler(DisplayApiPendingException.class)
    public ResponseEntity<ErrorResponse> handlePendingException(DisplayApiPendingException exception) {
        return ResponseEntity
            .status(HttpStatus.NOT_IMPLEMENTED)
            .body(new ErrorResponse(
                "DISPLAY_API_NOT_CONNECTED",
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
}
