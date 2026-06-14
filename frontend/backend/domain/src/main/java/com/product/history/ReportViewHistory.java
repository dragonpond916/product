package com.product.history;

import com.product.credit.CreditReportId;
import com.product.member.MemberId;
import java.time.LocalDateTime;
import java.util.Objects;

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
        this.memberId = Objects.requireNonNull(memberId, "회원 ID는 필수입니다.");
        this.reportId = Objects.requireNonNull(reportId, "리포트 ID는 필수입니다.");
        this.viewedAt = Objects.requireNonNull(viewedAt, "조회일시는 필수입니다.");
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
