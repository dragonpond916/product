package com.product.credit;

import com.product.exception.ExceptionType;
import com.product.validation.CreditAssert;

public record CreditScore(int value) {

    private static final int MIN_SCORE = 0;
    private static final int MAX_SCORE = 1000;

    public CreditScore {
        value = CreditAssert.requireBetween(value, MIN_SCORE, MAX_SCORE, ExceptionType.CREDIT_SCORE_OUT_OF_RANGE);
    }
}
