package com.product.command;

public record LogoutCommand(Long memberId, String refreshToken) {
}
