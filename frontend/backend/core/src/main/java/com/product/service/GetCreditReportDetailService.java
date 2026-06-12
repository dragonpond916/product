package com.product.service;

import com.product.credit.CreditReport;
import com.product.credit.CreditReportId;
import com.product.dto.request.CreditReportDetailRequest;
import com.product.dto.response.CreditReportDetailResponse;
import com.product.exception.CoreException;
import com.product.history.ReportViewHistory;
import com.product.mapper.CreditReportMapper;
import com.product.member.MemberId;
import com.product.port.CreditReportRepositoryPort;
import com.product.port.MemberRepositoryPort;
import com.product.port.ReportViewHistoryRepositoryPort;
import com.product.type.CoreErrorType;
import java.time.Clock;
import java.time.LocalDateTime;
import java.util.Objects;

public class GetCreditReportDetailService implements GetCreditReportDetailUseCase {

    private final MemberRepositoryPort memberRepositoryPort;
    private final CreditReportRepositoryPort creditReportRepositoryPort;
    private final ReportViewHistoryRepositoryPort reportViewHistoryRepositoryPort;
    private final CreditReportMapper creditReportMapper;
    private final Clock clock;

    public GetCreditReportDetailService(
        MemberRepositoryPort memberRepositoryPort,
        CreditReportRepositoryPort creditReportRepositoryPort,
        ReportViewHistoryRepositoryPort reportViewHistoryRepositoryPort,
        CreditReportMapper creditReportMapper,
        Clock clock
    ) {
        this.memberRepositoryPort = Objects.requireNonNull(memberRepositoryPort, "memberRepositoryPort must not be null");
        this.creditReportRepositoryPort = Objects.requireNonNull(creditReportRepositoryPort, "creditReportRepositoryPort must not be null");
        this.reportViewHistoryRepositoryPort = Objects.requireNonNull(reportViewHistoryRepositoryPort, "reportViewHistoryRepositoryPort must not be null");
        this.creditReportMapper = Objects.requireNonNull(creditReportMapper, "creditReportMapper must not be null");
        this.clock = Objects.requireNonNull(clock, "clock must not be null");
    }

    @Override
    public CreditReportDetailResponse getDetail(CreditReportDetailRequest request) {
        MemberId memberId = new MemberId(request.memberId());
        memberRepositoryPort.findById(memberId)
            .orElseThrow(() -> new CoreException(CoreErrorType.MEMBER_NOT_FOUND));

        CreditReport report = creditReportRepositoryPort.findById(new CreditReportId(request.reportId()))
            .orElseThrow(() -> new CoreException(CoreErrorType.CREDIT_REPORT_NOT_FOUND));

        reportViewHistoryRepositoryPort.save(
            ReportViewHistory.record(memberId, report.id(), LocalDateTime.now(clock))
        );

        return creditReportMapper.toDetailResponse(report);
    }
}
