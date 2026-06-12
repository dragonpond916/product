package com.product.history;

public record ReportViewHistoryId(Long value) {

    public ReportViewHistoryId {
        if (value == null || value <= 0) {
            throw new IllegalArgumentException("report view history id must be positive");
        }
    }
}
