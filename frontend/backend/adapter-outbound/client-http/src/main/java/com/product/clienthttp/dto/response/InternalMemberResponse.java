package com.product.clienthttp.dto.response;

import java.time.LocalDateTime;

public record InternalMemberResponse(
    Long memberId,
    String email,
    String role,
    LocalDateTime createdAt
) {
}
