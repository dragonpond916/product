package com.product.credit;

public record CreditReportId(String value) {

    public CreditReportId {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("credit report id must not be blank");
        }
    }
}
