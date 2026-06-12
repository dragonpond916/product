package com.product.dto.request;

public record LogoutRequest(Long memberId, String refreshToken) {
}
