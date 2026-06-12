package com.product.member;

public final class PasswordPolicy {

    private static final int MIN_LENGTH = 8;

    private PasswordPolicy() {
    }

    public static void requireValid(String rawPassword) {
        if (!isValid(rawPassword)) {
            throw new IllegalArgumentException("password must contain at least 8 characters with letters, digits and special characters");
        }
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
