package com.product.service;

import com.product.dto.request.CreditReportDetailRequest;
import com.product.dto.response.CreditReportDetailResponse;

public interface GetCreditReportDetailUseCase {

    CreditReportDetailResponse getDetail(CreditReportDetailRequest request);
}
