package com.product.type;

public enum ReportSortType {
    ISSUED_AT_ASC,
    ISSUED_AT_DESC,
    CREDIT_SCORE_ASC,
    CREDIT_SCORE_DESC;

    public static ReportSortType defaultSort() {
        return ISSUED_AT_DESC;
    }
}
