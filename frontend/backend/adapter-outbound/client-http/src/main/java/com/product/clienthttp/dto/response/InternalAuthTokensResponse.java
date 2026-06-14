package com.product.clienthttp.dto.response;

import java.time.LocalDateTime;

public record InternalAuthTokensResponse(
    String accessToken,
    LocalDateTime accessTokenExpiresAt,
    String refreshToken,
    LocalDateTime refreshTokenExpiresAt
) {
}
