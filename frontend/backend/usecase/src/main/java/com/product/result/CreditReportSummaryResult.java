package com.product.result;

import java.time.LocalDate;

public record CreditReportSummaryResult(
    String reportId,
    String title,
    int creditGrade,
    int creditScore,
    String issuerName,
    LocalDate issuedAt
) {
}
