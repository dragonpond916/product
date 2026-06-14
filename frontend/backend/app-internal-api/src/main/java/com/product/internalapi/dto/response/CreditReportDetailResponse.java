package com.product.internalapi.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CreditReportDetailResponse(
    String reportId,
    String title,
    int creditGrade,
    int creditScore,
    long totalDebtAmount,
    BigDecimal creditCardLimitUsageRate,
    int recentDelinquencyCount,
    String issuerName,
    LocalDate issuedAt,
    String maskedPersonalIdentifier
) {
}
