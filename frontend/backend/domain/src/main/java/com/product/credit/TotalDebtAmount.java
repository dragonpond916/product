package com.product.credit;

import com.product.exception.ExceptionType;
import com.product.validation.CreditAssert;

public record TotalDebtAmount(long value) {

    public TotalDebtAmount {
        value = CreditAssert.requireNonNegative(value, ExceptionType.TOTAL_DEBT_AMOUNT_NEGATIVE);
    }
}
