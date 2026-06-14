package com.product.credit;

import java.util.Locale;

public record Issuer(String name) {

    public Issuer {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("발급기관명은 비어 있을 수 없습니다.");
        }

        name = name.trim();
    }

    public boolean contains(String keyword) {
        return name.toLowerCase(Locale.ROOT).contains(keyword);
    }
}
