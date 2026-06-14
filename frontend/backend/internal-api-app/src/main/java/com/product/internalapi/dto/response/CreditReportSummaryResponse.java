package com.product.internalapi.dto.response;

import java.time.LocalDate;

public record CreditReportSummaryResponse(
    String reportId,
    String title,
    int creditGrade,
    int creditScore,
    String issuerName,
    LocalDate issuedAt
) {
}
