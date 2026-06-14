package com.product.display.service;

import com.product.display.dto.request.CreditReportSearchRequest;
import com.product.display.dto.response.CreditReportDetailResponse;
import com.product.display.dto.response.CreditReportSummaryResponse;
import com.product.display.dto.response.PageResponse;
import com.product.display.exception.DisplayApiPendingException;
import org.springframework.stereotype.Service;

@Service
public class DisplayCreditReportApiService {

    public PageResponse<CreditReportSummaryResponse> search(
        String authorizationHeader,
        CreditReportSearchRequest request
    ) {
        throw new DisplayApiPendingException("display report search is not connected yet");
    }

    public CreditReportDetailResponse getDetail(String authorizationHeader, String reportId) {
        throw new DisplayApiPendingException("display report detail is not connected yet");
    }
}
