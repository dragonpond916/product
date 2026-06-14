package com.product.member;

import com.product.exception.ExceptionType;
import com.product.validation.MemberAssert;
import java.util.Locale;

public record Email(String value) {

    public Email {
        MemberAssert.requireNotBlank(value, ExceptionType.EMAIL_REQUIRED);
        String normalized = value.trim().toLowerCase(Locale.ROOT);
        MemberAssert.requireEmailFormat(normalized, ExceptionType.EMAIL_FORMAT_INVALID);

        value = normalized;
    }
}
