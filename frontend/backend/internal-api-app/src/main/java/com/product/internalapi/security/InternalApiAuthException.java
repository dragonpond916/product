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
            "access token is required"
        );
    }

    public static InternalApiAuthException invalidAccessToken() {
        return new InternalApiAuthException(
            HttpStatus.UNAUTHORIZED,
            "INVALID_ACCESS_TOKEN",
            "access token is invalid"
        );
    }

    public static InternalApiAuthException forbiddenMemberAccess() {
        return new InternalApiAuthException(
            HttpStatus.FORBIDDEN,
            "FORBIDDEN_MEMBER_ACCESS",
            "member access is forbidden"
        );
    }

    public HttpStatus status() {
        return status;
    }

    public String code() {
        return code;
    }
}
