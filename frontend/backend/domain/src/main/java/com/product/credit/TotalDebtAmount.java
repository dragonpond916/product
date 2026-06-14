package com.product.credit;

public record TotalDebtAmount(long value) {

    public TotalDebtAmount {
        if (value < 0) {
            throw new IllegalArgumentException("총 부채 금액은 0 이상이어야 합니다.");
        }
    }
}
