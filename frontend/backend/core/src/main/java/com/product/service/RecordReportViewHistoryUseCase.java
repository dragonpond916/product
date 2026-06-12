package com.product.service;

import com.product.dto.request.RecordReportViewHistoryRequest;
import com.product.dto.response.ReportViewHistoryResponse;

public interface RecordReportViewHistoryUseCase {

    ReportViewHistoryResponse record(RecordReportViewHistoryRequest request);
}
