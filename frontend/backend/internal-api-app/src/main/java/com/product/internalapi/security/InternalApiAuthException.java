package com.product.internalapi.security;

import org.springframework.http.HttpStatus;

public class InternalApiAuthException extends RuntimeException {

    private final HttpStatus status;

    private final String code;

    private InternalApiAuthException(HttpStatus status, String code, String message) {
        super(message);
        this.status = status;
        this.code = code;
    }

    public static InternalApiAuthException accessTokenRequired() {
        return new InternalApiAuthException(
            HttpStatus.UNAUTHORIZED,
            "ACCESS_TOKEN_REQUIRED",
            "액세스 토큰이 필요합니다."
        );
    }

    public static InternalApiAuthException invalidAccessToken() {
        return new InternalApiAuthException(
            HttpStatus.UNAUTHORIZED,
            "INVALID_ACCESS_TOKEN",
            "액세스 토큰이 유효하지 않습니다."
        );
    }

    public static InternalApiAuthException forbiddenMemberAccess() {
        return new InternalApiAuthException(
            HttpStatus.FORBIDDEN,
            "FORBIDDEN_MEMBER_ACCESS",
            "해당 회원 데이터에 접근할 권한이 없습니다."
        );
    }

    public HttpStatus status() {
        return status;
    }

    public String code() {
        return code;
    }
}
