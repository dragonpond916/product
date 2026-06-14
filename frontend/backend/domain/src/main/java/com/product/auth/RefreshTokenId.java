package com.product.auth;

public record RefreshTokenId(Long value) {

    public RefreshTokenId {
        if (value == null || value <= 0) {
            throw new IllegalArgumentException("리프레시 토큰 ID는 양수여야 합니다.");
        }
    }
}
