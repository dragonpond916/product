package com.product.internalapi.dto.request;

import jakarta.validation.constraints.NotBlank;

public record ReissueTokenRequest(
    @NotBlank
    String refreshToken
) {
}
