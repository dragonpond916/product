package com.product.display.auth;

import com.product.display.dto.response.AuthTokensResponse;

public record DisplayAuthResult(
    AuthTokensResponse response,
    String refreshToken
) {
}
