package com.product.dto.request;

import com.product.type.ReportSortType;
import java.time.LocalDate;

public record CreditReportSearchRequest(
    String keyword,
    Integer grade,
    LocalDate issuedFrom,
    LocalDate issuedTo,
    ReportSortType sort,
    int page,
    int size
) {
}
