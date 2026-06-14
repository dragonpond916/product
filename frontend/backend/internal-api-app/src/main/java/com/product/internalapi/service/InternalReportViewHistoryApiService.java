package com.product.internalapi.service;

import com.product.internalapi.dto.request.RecordReportViewHistoryRequest;
import com.product.internalapi.dto.request.ReportViewHistorySearchRequest;
import com.product.internalapi.dto.response.PageResponse;
import com.product.internalapi.dto.response.ReportViewHistoryResponse;
import com.product.internalapi.mapper.InternalReportViewHistoryApiMapper;
import com.product.result.PageResult;
import com.product.result.ReportViewHistoryResult;
import com.product.service.RecordReportViewHistoryUseCase;
import com.product.service.SearchMyReportViewHistoriesUseCase;
import java.util.Objects;
import org.springframework.stereotype.Service;

@Service
public class InternalReportViewHistoryApiService {

    private final RecordReportViewHistoryUseCase recordReportViewHistoryUseCase;
    private final SearchMyReportViewHistoriesUseCase searchMyReportViewHistoriesUseCase;
    private final InternalReportViewHistoryApiMapper mapper;

    public InternalReportViewHistoryApiService(
        RecordReportViewHistoryUseCase recordReportViewHistoryUseCase,
        SearchMyReportViewHistoriesUseCase searchMyReportViewHistoriesUseCase,
        InternalReportViewHistoryApiMapper mapper
    ) {
        this.recordReportViewHistoryUseCase = Objects.requireNonNull(recordReportViewHistoryUseCase, "recordReportViewHistoryUseCase must not be null");
        this.searchMyReportViewHistoriesUseCase = Objects.requireNonNull(searchMyReportViewHistoriesUseCase, "searchMyReportViewHistoriesUseCase must not be null");
        this.mapper = Objects.requireNonNull(mapper, "mapper must not be null");
    }

    public ReportViewHistoryResponse record(Long memberId, RecordReportViewHistoryRequest request) {
        return mapper.toResponse(
            recordReportViewHistoryUseCase.record(mapper.toCommand(memberId, request))
        );
    }

    public PageResponse<ReportViewHistoryResponse> searchByMemberId(
        Long memberId,
        ReportViewHistorySearchRequest request
    ) {
        PageResult<ReportViewHistoryResult> result = searchMyReportViewHistoriesUseCase.searchMyHistories(
            mapper.toQuery(memberId, request)
        );

        return mapper.toPageResponse(result);
    }
}
