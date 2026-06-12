package com.product.credit;

public record PersonalIdentifier(String value) {

    public PersonalIdentifier {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("personal identifier must not be blank");
        }

        value = value.trim();
    }

    public MaskedPersonalIdentifier mask() {
        String digitsOnly = value.replaceAll("[^0-9]", "");
        if (digitsOnly.length() >= 7) {
            return new MaskedPersonalIdentifier(digitsOnly.substring(0, 6) + "-" + digitsOnly.charAt(6) + "******");
        }

        if (value.length() <= 2) {
            return new MaskedPersonalIdentifier("*".repeat(value.length()));
        }

        return new MaskedPersonalIdentifier(value.charAt(0) + "*".repeat(value.length() - 2) + value.charAt(value.length() - 1));
    }
}
