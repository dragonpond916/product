package com.product.auth;

import com.product.exception.ExceptionType;
import com.product.validation.AuthAssert;

public record TokenHash(String value) {

    public TokenHash {
        value = AuthAssert.requireNotBlank(value, ExceptionType.TOKEN_HASH_REQUIRED);
    }
}
