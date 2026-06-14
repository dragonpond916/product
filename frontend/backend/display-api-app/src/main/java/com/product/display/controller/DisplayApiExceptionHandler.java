package com.product.display.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.product.display.dto.response.ErrorResponse;
import com.product.display.exception.DisplayApiAuthException;
import com.product.display.exception.DisplayApiPendingException;
import com.product.clienthttp.exception.InternalApiClientException;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import java.time.LocalDateTime;
import java.util.Objects;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.util.StringUtils;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice
public class DisplayApiExceptionHandler {

    private static final String MESSAGE_FIELD = "message";

    private final ObjectMapper objectMapper;

    public DisplayApiExceptionHandler(ObjectMapper objectMapper) {
        this.objectMapper = Objects.requireNonNull(objectMapper, "objectMapper must not be null");
    }

    @ExceptionHandler(DisplayApiAuthException.class)
    public ResponseEntity<ErrorResponse> handleAuthException(DisplayApiAuthException exception) {
        return ResponseEntity
            .status(exception.status())
            .body(new ErrorResponse(
                exception.code(),
                exception.getMessage(),
                LocalDateTime.now()
            ));
    }

    @ExceptionHandler(InternalApiClientException.class)
    public ResponseEntity<ErrorResponse> handleInternalApiClientException(InternalApiClientException exception) {
        return ResponseEntity
            .status(HttpStatusCode.valueOf(exception.statusCode()))
            .body(new ErrorResponse(
                "INTERNAL_API_REQUEST_FAILED",
                internalApiErrorMessage(exception),
                LocalDateTime.now()
            ));
    }

    @ExceptionHandler(DisplayApiPendingException.class)
    public ResponseEntity<ErrorResponse> handlePendingException(DisplayApiPendingException exception) {
        return ResponseEntity
            .status(HttpStatus.NOT_IMPLEMENTED)
            .body(new ErrorResponse(
                "DISPLAY_API_NOT_CONNECTED",
                "디스플레이 API 기능이 아직 연결되지 않았습니다.",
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

    private String internalApiErrorMessage(InternalApiClientException exception) {
        String responseBody = exception.responseBody();
        if (!StringUtils.hasText(responseBody)) {
            return "내부 API 요청 처리 중 오류가 발생했습니다.";
        }

        try {
            JsonNode body = objectMapper.readTree(responseBody);
            JsonNode message = body.get(MESSAGE_FIELD);

            if (message != null && message.isTextual() && StringUtils.hasText(message.asText())) {
                return message.asText();
            }
        } catch (JsonProcessingException ignored) {
            return "내부 API 요청 처리 중 오류가 발생했습니다.";
        }

        return "내부 API 요청 처리 중 오류가 발생했습니다.";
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

        if (StringUtils.hasText(exception.getMessage())) {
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
}
