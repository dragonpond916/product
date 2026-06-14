package com.product.service;

import com.product.query.CreditReportSearchQuery;
import com.product.result.CreditReportSummaryResult;
import com.product.result.PageResult;

public interface SearchCreditReportsUseCase {

    PageResult<CreditReportSummaryResult> search(CreditReportSearchQuery request);
}
