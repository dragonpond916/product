package com.product.internalapi.dto.response;

import java.time.LocalDateTime;

public record AuthTokensResponse(
    String accessToken,
    LocalDateTime accessTokenExpiresAt,
    String refreshToken,
    LocalDateTime refreshTokenExpiresAt
) {
}
