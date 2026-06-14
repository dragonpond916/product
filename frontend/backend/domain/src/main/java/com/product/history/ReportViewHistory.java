package com.product.history;

import com.product.credit.CreditReportId;
import com.product.exception.ExceptionType;
import com.product.member.MemberId;
import com.product.validation.HistoryAssert;
import java.time.LocalDateTime;

public class ReportViewHistory {

    private final ReportViewHistoryId id;
    private final MemberId memberId;
    private final CreditReportId reportId;
    private final LocalDateTime viewedAt;

    public static ReportViewHistory record(MemberId memberId, CreditReportId reportId, LocalDateTime viewedAt) {
        return new ReportViewHistory(null, memberId, reportId, viewedAt);
    }

    public static ReportViewHistory restore(
        ReportViewHistoryId id,
        MemberId memberId,
        CreditReportId reportId,
        LocalDateTime viewedAt
    ) {
        return new ReportViewHistory(id, memberId, reportId, viewedAt);
    }

    private ReportViewHistory(
        ReportViewHistoryId id,
        MemberId memberId,
        CreditReportId reportId,
        LocalDateTime viewedAt
    ) {
        this.id = id;
        this.memberId = HistoryAssert.requireNotNull(memberId, ExceptionType.REPORT_VIEW_HISTORY_MEMBER_ID_REQUIRED);
        this.reportId = HistoryAssert.requireNotNull(reportId, ExceptionType.REPORT_VIEW_HISTORY_REPORT_ID_REQUIRED);
        this.viewedAt = HistoryAssert.requireNotNull(viewedAt, ExceptionType.REPORT_VIEW_HISTORY_VIEWED_AT_REQUIRED);
    }

    public boolean isOwnedBy(MemberId ownerId) {
        return memberId.equals(ownerId);
    }

    public ReportViewHistoryId id() {
        return id;
    }

    public MemberId memberId() {
        return memberId;
    }

    public CreditReportId reportId() {
        return reportId;
    }

    public LocalDateTime viewedAt() {
        return viewedAt;
    }
}
