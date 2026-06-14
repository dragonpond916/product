package com.product.result;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record ReportViewHistoryResult(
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
