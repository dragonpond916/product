package com.product.credit;

import com.product.exception.ExceptionType;
import com.product.validation.CreditAssert;

public record RecentDelinquencyCount(int value) {

    public RecentDelinquencyCount {
        value = (int) CreditAssert.requireNonNegative(value, ExceptionType.RECENT_DELINQUENCY_COUNT_NEGATIVE);
    }
}
