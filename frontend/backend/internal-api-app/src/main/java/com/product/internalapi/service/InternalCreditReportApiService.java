package com.product.internalapi.service;

import com.product.internalapi.dto.request.CreditReportSearchRequest;
import com.product.internalapi.dto.response.CreditReportDetailResponse;
import com.product.internalapi.dto.response.CreditReportSummaryResponse;
import com.product.internalapi.dto.response.PageResponse;
import com.product.internalapi.mapper.InternalCreditReportApiMapper;
import com.product.result.CreditReportSummaryResult;
import com.product.result.PageResult;
import com.product.service.GetCreditReportDetailUseCase;
import com.product.service.SearchCreditReportsUseCase;
import java.util.Objects;
import org.springframework.stereotype.Service;

@Service
public class InternalCreditReportApiService {

    private final SearchCreditReportsUseCase searchCreditReportsUseCase;
    private final GetCreditReportDetailUseCase getCreditReportDetailUseCase;
    private final InternalCreditReportApiMapper mapper;

    public InternalCreditReportApiService(
        SearchCreditReportsUseCase searchCreditReportsUseCase,
        GetCreditReportDetailUseCase getCreditReportDetailUseCase,
        InternalCreditReportApiMapper mapper
    ) {
        this.searchCreditReportsUseCase = Objects.requireNonNull(searchCreditReportsUseCase, "searchCreditReportsUseCase must not be null");
        this.getCreditReportDetailUseCase = Objects.requireNonNull(getCreditReportDetailUseCase, "getCreditReportDetailUseCase must not be null");
        this.mapper = Objects.requireNonNull(mapper, "mapper must not be null");
    }

    public PageResponse<CreditReportSummaryResponse> search(Long memberId, CreditReportSearchRequest request) {
        PageResult<CreditReportSummaryResult> result = searchCreditReportsUseCase.search(
            mapper.toQuery(memberId, request)
        );

        return mapper.toSummaryPageResponse(result);
    }

    public CreditReportDetailResponse getDetail(Long memberId, String reportId) {
        return mapper.toResponse(
            getCreditReportDetailUseCase.getDetail(mapper.toDetailQuery(memberId, reportId))
        );
    }
}
