package com.product.member;

public record MemberId(Long value) {

    public MemberId {
        if (value == null || value <= 0) {
            throw new IllegalArgumentException("member id must be positive");
        }
    }
}
