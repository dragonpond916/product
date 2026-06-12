package com.product.auth;

public record RefreshTokenId(Long value) {

    public RefreshTokenId {
        if (value == null || value <= 0) {
            throw new IllegalArgumentException("refresh token id must be positive");
        }
    }
}
