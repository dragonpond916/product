package com.product.history;

public record ReportViewHistoryId(Long value) {

    public ReportViewHistoryId {
        if (value == null || value <= 0) {
            throw new IllegalArgumentException("조회이력 ID는 양수여야 합니다.");
        }
    }
}
