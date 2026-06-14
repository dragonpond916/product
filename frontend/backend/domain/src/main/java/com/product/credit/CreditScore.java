package com.product.credit;

public record CreditScore(int value) {

    private static final int MIN_SCORE = 0;
    private static final int MAX_SCORE = 1000;

    public CreditScore {
        if (value < MIN_SCORE || value > MAX_SCORE) {
            throw new IllegalArgumentException("신용점수는 0점 이상 1000점 이하이어야 합니다.");
        }
    }
}
