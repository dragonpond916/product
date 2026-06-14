package com.product.clienthttp.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record InternalReportViewHistoryResponse(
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
