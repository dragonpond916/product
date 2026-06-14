package com.product.clienthttp.dto.response;

import java.time.LocalDate;

public record InternalCreditReportSummaryResponse(
    String reportId,
    String title,
    int creditGrade,
    int creditScore,
    String issuerName,
    LocalDate issuedAt
) {
}
