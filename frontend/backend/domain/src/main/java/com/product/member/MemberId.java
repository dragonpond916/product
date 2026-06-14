package com.product.member;

public record MemberId(Long value) {

    public MemberId {
        if (value == null || value <= 0) {
            throw new IllegalArgumentException("회원 ID는 양수여야 합니다.");
        }
    }
}
