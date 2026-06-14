package com.product.internalapi.dto.response;

import java.time.LocalDateTime;

public record ErrorResponse(
    String code,
    String message,
    LocalDateTime occurredAt
) {
}
