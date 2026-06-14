package com.product.service;

import com.product.credit.CreditGrade;
import com.product.credit.CreditReport;
import com.product.exception.CoreException;
import com.product.query.CreditReportSearchQuery;
import com.product.result.CreditReportSummaryResult;
import com.product.result.PageResult;
import com.product.mapper.CreditReportMapper;
import com.product.member.MemberId;
import com.product.port.CreditReportRepositoryPort;
import com.product.port.CreditReportSearchCondition;
import com.product.port.MemberRepositoryPort;
import com.product.port.PortPageResult;
import com.product.type.CoreErrorType;
import com.product.type.ReportSortType;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class SearchCreditReportsService implements SearchCreditReportsUseCase {

    private static final int DEFAULT_PAGE = 1;
    private static final int DEFAULT_SIZE = 10;
    private static final int MAX_SIZE = 100;

    private final MemberRepositoryPort memberRepositoryPort;
    private final CreditReportRepositoryPort creditReportRepositoryPort;
    private final CreditReportMapper creditReportMapper;

    public SearchCreditReportsService(
        MemberRepositoryPort memberRepositoryPort,
        CreditReportRepositoryPort creditReportRepositoryPort,
        CreditReportMapper creditReportMapper
    ) {
        this.memberRepositoryPort = Objects.requireNonNull(memberRepositoryPort, "memberRepositoryPort must not be null");
        this.creditReportRepositoryPort = Objects.requireNonNull(creditReportRepositoryPort, "creditReportRepositoryPort must not be null");
        this.creditReportMapper = Objects.requireNonNull(creditReportMapper, "creditReportMapper must not be null");
    }

    @Override
    public PageResult<CreditReportSummaryResult> search(CreditReportSearchQuery request) {
        MemberId memberId = new MemberId(request.memberId());
        memberRepositoryPort.findById(memberId)
            .orElseThrow(() -> new CoreException(CoreErrorType.MEMBER_NOT_FOUND));

        CreditReportSearchCondition condition = toCondition(request);
        PortPageResult<CreditReport> result = creditReportRepositoryPort.search(condition);
        List<CreditReportSummaryResult> content = new ArrayList<>();

        for (CreditReport report : result.content()) {
            content.add(creditReportMapper.toSummaryResult(report));
        }

        return new PageResult<>(
            content,
            result.page(),
            result.size(),
            result.totalElements(),
            result.totalPages(),
            result.hasNext()
        );
    }

    private CreditReportSearchCondition toCondition(CreditReportSearchQuery request) {
        MemberId memberId = new MemberId(request.memberId());
        CreditGrade grade = request.grade() == null ? null : new CreditGrade(request.grade());
        ReportSortType sort = request.sort() == null ? ReportSortType.defaultSort() : request.sort();

        return new CreditReportSearchCondition(
            memberId,
            request.keyword(),
            grade,
            request.issuedFrom(),
            request.issuedTo(),
            sort,
            normalizePage(request.page()),
            normalizeSize(request.size())
        );
    }

    private int normalizePage(int page) {
        if (page < DEFAULT_PAGE) {
            return DEFAULT_PAGE;
        }

        return page;
    }

    private int normalizeSize(int size) {
        if (size <= 0) {
            return DEFAULT_SIZE;
        }

        return Math.min(size, MAX_SIZE);
    }
}
