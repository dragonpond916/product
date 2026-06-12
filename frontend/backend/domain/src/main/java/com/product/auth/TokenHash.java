package com.product.auth;

public record TokenHash(String value) {

    public TokenHash {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("token hash must not be blank");
        }
    }
}
