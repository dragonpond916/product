package com.product.credit;

public record RecentDelinquencyCount(int value) {

    public RecentDelinquencyCount {
        if (value < 0) {
            throw new IllegalArgumentException("recent delinquency count must be zero or positive");
        }
    }
}
