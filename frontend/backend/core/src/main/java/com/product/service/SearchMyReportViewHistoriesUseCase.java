package com.product.service;

import com.product.dto.request.ReportViewHistorySearchRequest;
import com.product.dto.response.PageResponse;
import com.product.dto.response.ReportViewHistoryResponse;

public interface SearchMyReportViewHistoriesUseCase {

    PageResponse<ReportViewHistoryResponse> searchMyHistories(ReportViewHistorySearchRequest request);
}
