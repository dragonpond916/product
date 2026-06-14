package com.product.service;

import com.product.query.ReportViewHistorySearchQuery;
import com.product.result.PageResult;
import com.product.result.ReportViewHistoryResult;

public interface SearchMyReportViewHistoriesUseCase {

    PageResult<ReportViewHistoryResult> searchMyHistories(ReportViewHistorySearchQuery request);
}
