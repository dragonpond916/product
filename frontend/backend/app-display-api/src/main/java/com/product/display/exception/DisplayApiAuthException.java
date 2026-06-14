package com.product.display.exception;

import org.springframework.http.HttpStatus;

public class DisplayApiAuthException extends RuntimeException {

    private final HttpStatus status;

    private final String code;

    private DisplayApiAuthException(HttpStatus status, String code, String message) {
        super(message);
        this.status = status;
        this.code = code;
    }

    public static DisplayApiAuthException accessTokenRequired() {
        return new DisplayApiAuthException(
            HttpStatus.UNAUTHORIZED,
            "ACCESS_TOKEN_REQUIRED",
            "액세스 토큰이 필요합니다."
        );
    }

    public static DisplayApiAuthException invalidAccessToken() {
        return new DisplayApiAuthException(
            HttpStatus.UNAUTHORIZED,
            "INVALID_ACCESS_TOKEN",
            "액세스 토큰이 유효하지 않습니다."
        );
    }

    public static DisplayApiAuthException refreshTokenRequired() {
        return new DisplayApiAuthException(
            HttpStatus.UNAUTHORIZED,
            "REFRESH_TOKEN_REQUIRED",
            "리프레시 토큰이 필요합니다."
        );
    }

    public HttpStatus status() {
        return status;
    }

    public String code() {
        return code;
    }
}
