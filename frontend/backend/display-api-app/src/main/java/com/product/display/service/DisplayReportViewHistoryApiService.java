package com.product.display.service;

import com.product.display.dto.request.ReportViewHistorySearchRequest;
import com.product.display.dto.response.PageResponse;
import com.product.display.dto.response.ReportViewHistoryResponse;
import com.product.display.exception.DisplayApiPendingException;
import org.springframework.stereotype.Service;

@Service
public class DisplayReportViewHistoryApiService {

    public PageResponse<ReportViewHistoryResponse> searchMyHistories(
        String authorizationHeader,
        ReportViewHistorySearchRequest request
    ) {
        throw new DisplayApiPendingException("display report history search is not connected yet");
    }
}
