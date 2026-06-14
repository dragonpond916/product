package com.product.validation;

import com.product.exception.ExceptionType;
import com.product.exception.MemberException;
import java.util.regex.Pattern;

public final class MemberAssert {

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
        "^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,}$",
        Pattern.CASE_INSENSITIVE
    );

    private MemberAssert() {
    }

    public static Long requirePositive(Long value, ExceptionType exceptionType) {
        if (value == null || value <= 0) {
            throw new MemberException(exceptionType);
        }

        return value;
    }

    public static String requireNotBlank(String value, ExceptionType exceptionType) {
        if (value == null || value.isBlank()) {
            throw new MemberException(exceptionType);
        }

        return value;
    }

    public static <T> T requireNotNull(T value, ExceptionType exceptionType) {
        if (value == null) {
            throw new MemberException(exceptionType);
        }

        return value;
    }

    public static void requireEmailFormat(String value, ExceptionType exceptionType) {
        if (!EMAIL_PATTERN.matcher(value).matches()) {
            throw new MemberException(exceptionType);
        }
    }

    public static void requirePasswordPolicy(boolean valid, ExceptionType exceptionType) {
        if (!valid) {
            throw new MemberException(exceptionType);
        }
    }
}
