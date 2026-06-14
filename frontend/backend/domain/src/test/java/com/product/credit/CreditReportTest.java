package com.product.credit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;
import com.product.member.MemberId;
import java.time.LocalDate;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class CreditReportTest {

    @Test
    void restoreCreditReportWithValidIndicators() {
        CreditReport report = createReport();

        assertThat(report.matchesKeyword("product")).isTrue();
        assertThat(report.matchesKeyword("credit")).isTrue();
        assertThat(report.hasGrade(new CreditGrade(3))).isTrue();
        assertThat(report.isIssuedBetween(LocalDate.of(2026, 1, 1), LocalDate.of(2026, 12, 31))).isTrue();
    }

    @Test
    void maskPersonalIdentifier() {
        CreditReport report = createReport();

        MaskedPersonalIdentifier masked = report.maskPersonalIdentifier();

        assertThat(masked.value()).isEqualTo("900101-1******");
    }

    @Test
    void rejectInvalidCreditIndicators() {
        assertThatThrownBy(() -> new CreditGrade(11))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new CreditScore(1001))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new TotalDebtAmount(-1))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new CreditCardLimitUsageRate(BigDecimal.valueOf(100.01)))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new RecentDelinquencyCount(-1))
            .isInstanceOf(IllegalArgumentException.class);
    }

    private CreditReport createReport() {
        LocalDateTime now = LocalDateTime.of(2026, 6, 12, 10, 0);

        return CreditReport.restore(
            new CreditReportId("CR-00001"),
            new MemberId(1L),
            new CreditReportTitle("Product Credit Report"),
            new CreditGrade(3),
            new CreditScore(820),
            new TotalDebtAmount(12_000_000L),
            new CreditCardLimitUsageRate(BigDecimal.valueOf(48.50)),
            new RecentDelinquencyCount(0),
            new Issuer("Product Credit Agency"),
            new IssuedDate(LocalDate.of(2026, 6, 1)),
            new PersonalIdentifier("900101-1000001"),
            now,
            now
        );
    }
}
