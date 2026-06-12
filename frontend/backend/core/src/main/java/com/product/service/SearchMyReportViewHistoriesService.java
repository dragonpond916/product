package com.product.service;

import com.product.dto.request.ReportViewHistorySearchRequest;
import com.product.dto.response.PageResponse;
import com.product.dto.response.ReportViewHistoryResponse;
import com.product.exception.CoreException;
import com.product.mapper.ReportViewHistoryMapper;
import com.product.member.MemberId;
import com.product.port.MemberRepositoryPort;
import com.product.port.PageResult;
import com.product.port.ReportViewHistoryRepositoryPort;
import com.product.port.ReportViewHistoryRow;
import com.product.type.CoreErrorType;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class SearchMyReportViewHistoriesService implements SearchMyReportViewHistoriesUseCase {

    private static final int DEFAULT_PAGE = 1;
    private static final int DEFAULT_SIZE = 10;
    private static final int MAX_SIZE = 100;

    private final MemberRepositoryPort memberRepositoryPort;
    private final ReportViewHistoryRepositoryPort reportViewHistoryRepositoryPort;
    private final ReportViewHistoryMapper reportViewHistoryMapper;

    public SearchMyReportViewHistoriesService(
        MemberRepositoryPort memberRepositoryPort,
        ReportViewHistoryRepositoryPort reportViewHistoryRepositoryPort,
        ReportViewHistoryMapper reportViewHistoryMapper
    ) {
        this.memberRepositoryPort = Objects.requireNonNull(memberRepositoryPort, "memberRepositoryPort must not be null");
        this.reportViewHistoryRepositoryPort = Objects.requireNonNull(reportViewHistoryRepositoryPort, "reportViewHistoryRepositoryPort must not be null");
        this.reportViewHistoryMapper = Objects.requireNonNull(reportViewHistoryMapper, "reportViewHistoryMapper must not be null");
    }

    @Override
    public PageResponse<ReportViewHistoryResponse> searchMyHistories(ReportViewHistorySearchRequest request) {
        MemberId memberId = new MemberId(request.memberId());
        memberRepositoryPort.findById(memberId)
            .orElseThrow(() -> new CoreException(CoreErrorType.MEMBER_NOT_FOUND));

        PageResult<ReportViewHistoryRow> result = reportViewHistoryRepositoryPort.searchByMemberId(
            memberId,
            normalizePage(request.page()),
            normalizeSize(request.size())
        );
        List<ReportViewHistoryResponse> content = new ArrayList<>();

        for (ReportViewHistoryRow row : result.content()) {
            content.add(reportViewHistoryMapper.toResponse(row));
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
