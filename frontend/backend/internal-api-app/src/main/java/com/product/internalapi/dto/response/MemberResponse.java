package com.product.internalapi.dto.response;

import java.time.LocalDateTime;

public record MemberResponse(
    Long memberId,
    String email,
    String role,
    LocalDateTime createdAt
) {
}
