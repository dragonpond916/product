package com.product.credit;

import com.product.exception.ExceptionType;
import com.product.validation.CreditAssert;
import java.math.BigDecimal;

public record CreditCardLimitUsageRate(BigDecimal value) {

    private static final BigDecimal MIN_RATE = BigDecimal.ZERO;
    private static final BigDecimal MAX_RATE = BigDecimal.valueOf(100);

    public CreditCardLimitUsageRate {
        value = CreditAssert.requireRate(
            value,
            MIN_RATE,
            MAX_RATE,
            ExceptionType.CREDIT_CARD_LIMIT_USAGE_RATE_REQUIRED,
            ExceptionType.CREDIT_CARD_LIMIT_USAGE_RATE_OUT_OF_RANGE
        );
    }
}
