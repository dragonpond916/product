package com.product.auth;

import com.product.exception.ExceptionType;
import com.product.validation.AuthAssert;
import java.time.LocalDateTime;

public record AuthToken(String value, LocalDateTime issuedAt, LocalDateTime expiresAt) {

    public AuthToken {
        value = AuthAssert.requireNotBlank(value, ExceptionType.AUTH_TOKEN_REQUIRED);
        issuedAt = AuthAssert.requireNotNull(issuedAt, ExceptionType.TOKEN_ISSUED_AT_REQUIRED);
        AuthAssert.requireAfter(expiresAt, issuedAt, ExceptionType.TOKEN_EXPIRY_AFTER_ISSUED_AT_REQUIRED);
    }

    public boolean isExpired(LocalDateTime now) {
        return !expiresAt.isAfter(now);
    }
}
