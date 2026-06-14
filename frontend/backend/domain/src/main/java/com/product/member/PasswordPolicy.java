package com.product.member;

import com.product.exception.ExceptionType;
import com.product.validation.MemberAssert;

public final class PasswordPolicy {

    private static final int MIN_LENGTH = 8;

    private PasswordPolicy() {
    }

    public static void requireValid(String rawPassword) {
        MemberAssert.requirePasswordPolicy(isValid(rawPassword), ExceptionType.PASSWORD_POLICY_VIOLATION);
    }

    public static boolean isValid(String rawPassword) {
        if (rawPassword == null || rawPassword.length() < MIN_LENGTH) {
            return false;
        }

        boolean hasLetter = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        for (int index = 0; index < rawPassword.length(); index++) {
            char current = rawPassword.charAt(index);

            if (Character.isLetter(current)) {
                hasLetter = true;
                continue;
            }

            if (Character.isDigit(current)) {
                hasDigit = true;
                continue;
            }

            hasSpecial = true;
        }

        return hasLetter && hasDigit && hasSpecial;
    }
}
