package com.product.auth;

import java.time.LocalDateTime;

public record AuthToken(String value, LocalDateTime issuedAt, LocalDateTime expiresAt) {

    public AuthToken {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("auth token must not be blank");
        }
        if (issuedAt == null) {
            throw new IllegalArgumentException("issuedAt must not be null");
        }
        if (expiresAt == null || !expiresAt.isAfter(issuedAt)) {
            throw new IllegalArgumentException("expiresAt must be after issuedAt");
        }
    }

    public boolean isExpired(LocalDateTime now) {
        return !expiresAt.isAfter(now);
    }
}
