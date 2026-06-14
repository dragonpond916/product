package com.product.result;

import java.time.LocalDateTime;

public record AuthTokensResult(
    String accessToken,
    LocalDateTime accessTokenExpiresAt,
    String refreshToken,
    LocalDateTime refreshTokenExpiresAt
) {
}
