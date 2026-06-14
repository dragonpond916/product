package com.product.clienthttp;

import com.product.clienthttp.dto.request.InternalCreditReportSearchRequest;
import com.product.clienthttp.dto.request.InternalLoginRequest;
import com.product.clienthttp.dto.request.InternalLogoutRequest;
import com.product.clienthttp.dto.request.InternalReissueTokenRequest;
import com.product.clienthttp.dto.request.InternalReportViewHistorySearchRequest;
import com.product.clienthttp.dto.request.InternalSignUpRequest;
import com.product.clienthttp.dto.response.InternalAuthTokensResponse;
import com.product.clienthttp.dto.response.InternalCreditReportDetailResponse;
import com.product.clienthttp.dto.response.InternalCreditReportSummaryResponse;
import com.product.clienthttp.dto.response.InternalLogoutResponse;
import com.product.clienthttp.dto.response.InternalMemberResponse;
import com.product.clienthttp.dto.response.InternalPageResponse;
import com.product.clienthttp.dto.response.InternalReportViewHistoryResponse;

public interface InternalApiClient {

    InternalMemberResponse signUp(InternalSignUpRequest request);

    InternalAuthTokensResponse login(InternalLoginRequest request);

    InternalAuthTokensResponse reissue(InternalReissueTokenRequest request);

    InternalLogoutResponse logout(String authorizationHeader, InternalLogoutRequest request);

    InternalPageResponse<InternalCreditReportSummaryResponse> searchReports(
        String authorizationHeader,
        InternalCreditReportSearchRequest request
    );

    InternalCreditReportDetailResponse getReportDetail(String authorizationHeader, String reportId);

    InternalPageResponse<InternalReportViewHistoryResponse> searchReportViewHistories(
        String authorizationHeader,
        Long memberId,
        InternalReportViewHistorySearchRequest request
    );
}
