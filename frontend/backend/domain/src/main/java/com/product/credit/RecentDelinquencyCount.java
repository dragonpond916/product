package com.product.credit;

public record RecentDelinquencyCount(int value) {

    public RecentDelinquencyCount {
        if (value < 0) {
            throw new IllegalArgumentException("최근 연체 건수는 0 이상이어야 합니다.");
        }
    }
}
