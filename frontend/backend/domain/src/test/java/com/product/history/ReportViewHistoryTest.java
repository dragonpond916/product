package com.product.history;

import static org.assertj.core.api.Assertions.assertThat;

import com.product.credit.CreditReportId;
import com.product.member.MemberId;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class ReportViewHistoryTest {

    @Test
    void recordEveryDetailViewWithoutDeduplication() {
        MemberId memberId = new MemberId(1L);
        CreditReportId reportId = new CreditReportId("CR-00001");

        ReportViewHistory firstHistory = ReportViewHistory.record(
            memberId,
            reportId,
            LocalDateTime.of(2026, 6, 12, 10, 0)
        );
        ReportViewHistory secondHistory = ReportViewHistory.record(
            memberId,
            reportId,
            LocalDateTime.of(2026, 6, 12, 10, 1)
        );

        assertThat(firstHistory.isOwnedBy(memberId)).isTrue();
        assertThat(secondHistory.isOwnedBy(memberId)).isTrue();
        assertThat(firstHistory.reportId()).isEqualTo(secondHistory.reportId());
        assertThat(firstHistory.viewedAt()).isBefore(secondHistory.viewedAt());
    }
}
