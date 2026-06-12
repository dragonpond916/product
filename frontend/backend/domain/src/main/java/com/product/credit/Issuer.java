package com.product.credit;

import java.util.Locale;

public record Issuer(String name) {

    public Issuer {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("issuer name must not be blank");
        }

        name = name.trim();
    }

    public boolean contains(String keyword) {
        return name.toLowerCase(Locale.ROOT).contains(keyword);
    }
}
