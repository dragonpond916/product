package com.product.auth;

public record TokenHash(String value) {

    public TokenHash {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("토큰 해시는 비어 있을 수 없습니다.");
        }
    }
}
