package com.product.credit;

import com.product.exception.ExceptionType;
import com.product.validation.CreditAssert;

public record CreditGrade(int value) {

    private static final int BEST_GRADE = 1;
    private static final int WORST_GRADE = 10;

    public CreditGrade {
        value = CreditAssert.requireBetween(value, BEST_GRADE, WORST_GRADE, ExceptionType.CREDIT_GRADE_OUT_OF_RANGE);
    }
}
