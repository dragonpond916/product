package com.product.port;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record ReportViewHistoryRow(
    Long historyId,
    String reportId,
    String title,
    int creditGrade,
    int creditScore,
    String issuerName,
    LocalDate issuedAt,
    LocalDateTime viewedAt
) {
}
