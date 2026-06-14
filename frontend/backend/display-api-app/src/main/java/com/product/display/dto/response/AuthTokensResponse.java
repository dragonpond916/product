package com.product.display.dto.response;

import java.time.LocalDateTime;

public record AuthTokensResponse(
    String accessToken,
    LocalDateTime accessTokenExpiresAt
) {
}
