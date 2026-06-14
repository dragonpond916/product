package com.product.history;

import com.product.exception.ExceptionType;
import com.product.validation.HistoryAssert;

public record ReportViewHistoryId(Long value) {

    public ReportViewHistoryId {
        value = HistoryAssert.requirePositive(value, ExceptionType.REPORT_VIEW_HISTORY_ID_POSITIVE);
    }
}
