package com.product.auth;

import java.time.LocalDateTime;

public record AuthToken(String value, LocalDateTime issuedAt, LocalDateTime expiresAt) {

    public AuthToken {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("인증 토큰은 비어 있을 수 없습니다.");
        }
        if (issuedAt == null) {
            throw new IllegalArgumentException("토큰 발급일시는 필수입니다.");
        }
        if (expiresAt == null || !expiresAt.isAfter(issuedAt)) {
            throw new IllegalArgumentException("토큰 만료일시는 발급일시 이후여야 합니다.");
        }
    }

    public boolean isExpired(LocalDateTime now) {
        return !expiresAt.isAfter(now);
    }
}
