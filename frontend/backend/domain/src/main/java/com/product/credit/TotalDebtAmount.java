package com.product.credit;

public record TotalDebtAmount(long value) {

    public TotalDebtAmount {
        if (value < 0) {
            throw new IllegalArgumentException("total debt amount must be zero or positive");
        }
    }
}
