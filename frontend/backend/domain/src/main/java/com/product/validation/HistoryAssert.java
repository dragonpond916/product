package com.product.validation;

import com.product.exception.ExceptionType;
import com.product.exception.HistoryException;

public final class HistoryAssert {

    private HistoryAssert() {
    }

    public static Long requirePositive(Long value, ExceptionType exceptionType) {
        if (value == null || value <= 0) {
            throw new HistoryException(exceptionType);
        }

        return value;
    }

    public static <T> T requireNotNull(T value, ExceptionType exceptionType) {
        if (value == null) {
            throw new HistoryException(exceptionType);
        }

        return value;
    }
}
