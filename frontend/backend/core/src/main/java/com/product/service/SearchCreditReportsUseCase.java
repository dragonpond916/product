package com.product.service;

import com.product.dto.request.CreditReportSearchRequest;
import com.product.dto.response.CreditReportSummaryResponse;
import com.product.dto.response.PageResponse;

public interface SearchCreditReportsUseCase {

    PageResponse<CreditReportSummaryResponse> search(CreditReportSearchRequest request);
}
