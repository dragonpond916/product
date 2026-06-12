package com.product.dto.response;

import java.time.LocalDateTime;

public record AuthTokensResponse(
    String accessToken,
    LocalDateTime accessTokenExpiresAt,
    String refreshToken,
    LocalDateTime refreshTokenExpiresAt
) {
}
