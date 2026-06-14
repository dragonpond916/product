package com.product.service;

import com.product.credit.CreditReport;
import com.product.credit.CreditReportId;
import com.product.command.RecordReportViewHistoryCommand;
import com.product.result.ReportViewHistoryResult;
import com.product.exception.CoreException;
import com.product.history.ReportViewHistory;
import com.product.mapper.ReportViewHistoryMapper;
import com.product.member.MemberId;
import com.product.port.CreditReportRepositoryPort;
import com.product.port.MemberRepositoryPort;
import com.product.port.ReportViewHistoryRepositoryPort;
import com.product.port.ReportViewHistoryRow;
import com.product.type.CoreErrorType;
import java.time.Clock;
import java.time.LocalDateTime;
import java.util.Objects;

public class RecordReportViewHistoryService implements RecordReportViewHistoryUseCase {

    private final MemberRepositoryPort memberRepositoryPort;
    private final CreditReportRepositoryPort creditReportRepositoryPort;
    private final ReportViewHistoryRepositoryPort reportViewHistoryRepositoryPort;
    private final ReportViewHistoryMapper reportViewHistoryMapper;
    private final Clock clock;

    public RecordReportViewHistoryService(
        MemberRepositoryPort memberRepositoryPort,
        CreditReportRepositoryPort creditReportRepositoryPort,
        ReportViewHistoryRepositoryPort reportViewHistoryRepositoryPort,
        ReportViewHistoryMapper reportViewHistoryMapper,
        Clock clock
    ) {
        this.memberRepositoryPort = Objects.requireNonNull(memberRepositoryPort, "memberRepositoryPort must not be null");
        this.creditReportRepositoryPort = Objects.requireNonNull(creditReportRepositoryPort, "creditReportRepositoryPort must not be null");
        this.reportViewHistoryRepositoryPort = Objects.requireNonNull(reportViewHistoryRepositoryPort, "reportViewHistoryRepositoryPort must not be null");
        this.reportViewHistoryMapper = Objects.requireNonNull(reportViewHistoryMapper, "reportViewHistoryMapper must not be null");
        this.clock = Objects.requireNonNull(clock, "clock must not be null");
    }

    @Override
    public ReportViewHistoryResult record(RecordReportViewHistoryCommand request) {
        MemberId memberId = new MemberId(request.memberId());
        memberRepositoryPort.findById(memberId)
            .orElseThrow(() -> new CoreException(CoreErrorType.MEMBER_NOT_FOUND));

        CreditReport report = creditReportRepositoryPort.findByIdAndMemberId(new CreditReportId(request.reportId()), memberId)
            .orElseThrow(() -> new CoreException(CoreErrorType.CREDIT_REPORT_NOT_FOUND));

        ReportViewHistory savedHistory = reportViewHistoryRepositoryPort.save(
            ReportViewHistory.record(memberId, report.id(), LocalDateTime.now(clock))
        );

        return reportViewHistoryMapper.toResult(toRow(savedHistory, report));
    }

    private ReportViewHistoryRow toRow(ReportViewHistory history, CreditReport report) {
        Long historyId = history.id() == null ? null : history.id().value();

        return new ReportViewHistoryRow(
            historyId,
            report.id().value(),
            report.title().value(),
            report.creditGrade().value(),
            report.creditScore().value(),
            report.issuer().name(),
            report.issuedDate().value(),
            history.viewedAt()
        );
    }
}
