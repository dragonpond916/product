package com.product.display.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record ReportViewHistoryResponse(
    String historyId,
    String reportId,
    String title,
    int creditGrade,
    int creditScore,
    String issuerName,
    LocalDate issuedAt,
    LocalDateTime viewedAt
) {
}
