package com.product.port;

import com.product.credit.CreditGrade;
import com.product.type.ReportSortType;
import java.time.LocalDate;

public record CreditReportSearchCondition(
    String keyword,
    CreditGrade grade,
    LocalDate issuedFrom,
    LocalDate issuedTo,
    ReportSortType sort,
    int page,
    int size
) {
}
