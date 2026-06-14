package com.product.credit;

import java.math.BigDecimal;

public record CreditCardLimitUsageRate(BigDecimal value) {

    private static final BigDecimal MIN_RATE = BigDecimal.ZERO;
    private static final BigDecimal MAX_RATE = BigDecimal.valueOf(100);

    public CreditCardLimitUsageRate {
        if (value == null) {
            throw new IllegalArgumentException("카드 한도 사용률은 필수입니다.");
        }
        if (value.compareTo(MIN_RATE) < 0 || value.compareTo(MAX_RATE) > 0) {
            throw new IllegalArgumentException("카드 한도 사용률은 0 이상 100 이하이어야 합니다.");
        }
    }
}
