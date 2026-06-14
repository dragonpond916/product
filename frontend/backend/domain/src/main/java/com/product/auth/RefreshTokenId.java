package com.product.auth;

import com.product.exception.ExceptionType;
import com.product.validation.AuthAssert;

public record RefreshTokenId(Long value) {

    public RefreshTokenId {
        value = AuthAssert.requirePositive(value, ExceptionType.REFRESH_TOKEN_ID_POSITIVE);
    }
}
