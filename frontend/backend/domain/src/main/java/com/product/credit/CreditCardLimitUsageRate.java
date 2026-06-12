package com.product.credit;

import java.math.BigDecimal;

public record CreditCardLimitUsageRate(BigDecimal value) {

    private static final BigDecimal MIN_RATE = BigDecimal.ZERO;
    private static final BigDecimal MAX_RATE = BigDecimal.valueOf(100);

    public CreditCardLimitUsageRate {
        if (value == null) {
            throw new IllegalArgumentException("credit card limit usage rate must not be null");
        }
        if (value.compareTo(MIN_RATE) < 0 || value.compareTo(MAX_RATE) > 0) {
            throw new IllegalArgumentException("credit card limit usage rate must be between 0 and 100");
        }
    }
}
