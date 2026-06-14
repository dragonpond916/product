package com.product.validation;

import com.product.exception.CreditException;
import com.product.exception.ExceptionType;
import java.math.BigDecimal;

public final class CreditAssert {

    private CreditAssert() {
    }

    public static String requireNotBlank(String value, ExceptionType exceptionType) {
        if (value == null || value.isBlank()) {
            throw new CreditException(exceptionType);
        }

        return value;
    }

    public static <T> T requireNotNull(T value, ExceptionType exceptionType) {
        if (value == null) {
            throw new CreditException(exceptionType);
        }

        return value;
    }

    public static int requireBetween(int value, int min, int max, ExceptionType exceptionType) {
        if (value < min || value > max) {
            throw new CreditException(exceptionType);
        }

        return value;
    }

    public static long requireNonNegative(long value, ExceptionType exceptionType) {
        if (value < 0) {
            throw new CreditException(exceptionType);
        }

        return value;
    }

    public static BigDecimal requireRate(
        BigDecimal value,
        BigDecimal min,
        BigDecimal max,
        ExceptionType nullExceptionType,
        ExceptionType rangeExceptionType
    ) {
        if (value == null) {
            throw new CreditException(nullExceptionType);
        }

        if (value.compareTo(min) < 0 || value.compareTo(max) > 0) {
            throw new CreditException(rangeExceptionType);
        }

        return value;
    }
}
