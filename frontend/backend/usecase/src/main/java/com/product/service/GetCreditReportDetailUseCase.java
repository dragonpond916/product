package com.product.service;

import com.product.query.CreditReportDetailQuery;
import com.product.result.CreditReportDetailResult;

public interface GetCreditReportDetailUseCase {

    CreditReportDetailResult getDetail(CreditReportDetailQuery request);
}
