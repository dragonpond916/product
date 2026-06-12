package com.product.credit;

public record MaskedPersonalIdentifier(String value) {

    public MaskedPersonalIdentifier {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("masked personal identifier must not be blank");
        }
    }
}
