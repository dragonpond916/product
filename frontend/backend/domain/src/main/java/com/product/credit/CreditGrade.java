package com.product.credit;

public record CreditGrade(int value) {

    private static final int BEST_GRADE = 1;
    private static final int WORST_GRADE = 10;

    public CreditGrade {
        if (value < BEST_GRADE || value > WORST_GRADE) {
            throw new IllegalArgumentException("신용등급은 1등급 이상 10등급 이하이어야 합니다.");
        }
    }
}
