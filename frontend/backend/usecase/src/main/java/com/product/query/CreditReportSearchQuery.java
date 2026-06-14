package com.product.query;

import com.product.type.ReportSortType;
import java.time.LocalDate;

public record CreditReportSearchQuery(
    Long memberId,
    String keyword,
    Integer grade,
    LocalDate issuedFrom,
    LocalDate issuedTo,
    ReportSortType sort,
    int page,
    int size
) {
}
