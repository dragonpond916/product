package com.product.member;

import com.product.exception.ExceptionType;
import com.product.validation.MemberAssert;

public record PasswordHash(String value) {

    public PasswordHash {
        value = MemberAssert.requireNotBlank(value, ExceptionType.PASSWORD_HASH_REQUIRED);
    }
}
