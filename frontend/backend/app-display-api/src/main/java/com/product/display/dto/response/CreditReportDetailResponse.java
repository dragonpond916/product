package com.product.display.dto.response;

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
    String maskedPersonalIdentifier,
    String scoreDescription,
    String riskComment
) {
}
