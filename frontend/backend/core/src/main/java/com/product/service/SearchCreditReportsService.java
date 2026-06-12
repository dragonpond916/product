package com.product.service;

import com.product.credit.CreditGrade;
import com.product.credit.CreditReport;
import com.product.dto.request.CreditReportSearchRequest;
import com.product.dto.response.CreditReportSummaryResponse;
import com.product.dto.response.PageResponse;
import com.product.mapper.CreditReportMapper;
import com.product.port.CreditReportRepositoryPort;
import com.product.port.CreditReportSearchCondition;
import com.product.port.PageResult;
import com.product.type.ReportSortType;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class SearchCreditReportsService implements SearchCreditReportsUseCase {

    private static final int DEFAULT_PAGE = 1;
    private static final int DEFAULT_SIZE = 10;
    private static final int MAX_SIZE = 100;

    private final CreditReportRepositoryPort creditReportRepositoryPort;
    private final CreditReportMapper creditReportMapper;

    public SearchCreditReportsService(
        CreditReportRepositoryPort creditReportRepositoryPort,
        CreditReportMapper creditReportMapper
    ) {
        this.creditReportRepositoryPort = Objects.requireNonNull(creditReportRepositoryPort, "creditReportRepositoryPort must not be null");
        this.creditReportMapper = Objects.requireNonNull(creditReportMapper, "creditReportMapper must not be null");
    }

    @Override
    public PageResponse<CreditReportSummaryResponse> search(CreditReportSearchRequest request) {
        CreditReportSearchCondition condition = toCondition(request);
        PageResult<CreditReport> result = creditReportRepositoryPort.search(condition);
        List<CreditReportSummaryResponse> content = new ArrayList<>();

        for (CreditReport report : result.content()) {
            content.add(creditReportMapper.toSummaryResponse(report));
        }

        return new PageResponse<>(
            content,
            result.page(),
            result.size(),
            result.totalElements(),
            result.totalPages(),
            result.hasNext()
        );
    }

    private CreditReportSearchCondition toCondition(CreditReportSearchRequest request) {
        CreditGrade grade = request.grade() == null ? null : new CreditGrade(request.grade());
        ReportSortType sort = request.sort() == null ? ReportSortType.defaultSort() : request.sort();

        return new CreditReportSearchCondition(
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
