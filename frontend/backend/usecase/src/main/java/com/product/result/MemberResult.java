package com.product.result;

import java.time.LocalDateTime;

public record MemberResult(
    Long memberId,
    String email,
    String role,
    LocalDateTime createdAt
) {
}
