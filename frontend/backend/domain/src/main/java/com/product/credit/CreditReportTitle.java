package com.product.credit;

import java.util.Locale;

public record CreditReportTitle(String value) {

    public CreditReportTitle {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("credit report title must not be blank");
        }

        value = value.trim();
    }

    public boolean contains(String keyword) {
        return value.toLowerCase(Locale.ROOT).contains(keyword);
    }
}
