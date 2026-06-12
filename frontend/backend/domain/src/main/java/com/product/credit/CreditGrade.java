package com.product.credit;

public record CreditGrade(int value) {

    private static final int BEST_GRADE = 1;
    private static final int WORST_GRADE = 10;

    public CreditGrade {
        if (value < BEST_GRADE || value > WORST_GRADE) {
            throw new IllegalArgumentException("credit grade must be between 1 and 10");
        }
    }
}
