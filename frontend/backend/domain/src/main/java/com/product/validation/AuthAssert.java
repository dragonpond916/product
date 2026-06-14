package com.product.validation;

import com.product.exception.AuthException;
import com.product.exception.AuthStateException;
import com.product.exception.ExceptionType;
import java.time.LocalDateTime;

public final class AuthAssert {

    private AuthAssert() {
    }

    public static String requireNotBlank(String value, ExceptionType exceptionType) {
        if (value == null || value.isBlank()) {
            throw new AuthException(exceptionType);
        }

        return value;
    }

    public static Long requirePositive(Long value, ExceptionType exceptionType) {
        if (value == null || value <= 0) {
            throw new AuthException(exceptionType);
        }

        return value;
    }

    public static <T> T requireNotNull(T value, ExceptionType exceptionType) {
        if (value == null) {
            throw new AuthException(exceptionType);
        }

        return value;
    }

    public static void requireAfter(
        LocalDateTime target,
        LocalDateTime base,
        ExceptionType exceptionType
    ) {
        if (target == null || !target.isAfter(base)) {
            throw new AuthException(exceptionType);
        }
    }

    public static void requireState(boolean condition, ExceptionType exceptionType) {
        if (!condition) {
            throw new AuthStateException(exceptionType);
        }
    }
}
