package com.product.clienthttp;

import com.product.clienthttp.dto.request.InternalLoginRequest;
import com.product.clienthttp.dto.request.InternalLogoutRequest;
import com.product.clienthttp.dto.request.InternalReissueTokenRequest;
import com.product.clienthttp.dto.request.InternalSignUpRequest;
import com.product.clienthttp.dto.response.InternalAuthTokensResponse;
import com.product.clienthttp.dto.response.InternalCreditReportDetailResponse;
import com.product.clienthttp.dto.response.InternalCreditReportSummaryResponse;
import com.product.clienthttp.dto.response.InternalLogoutResponse;
import com.product.clienthttp.dto.response.InternalMemberResponse;
import com.product.clienthttp.dto.response.InternalPageResponse;
import com.product.clienthttp.dto.response.InternalReportViewHistoryResponse;
import java.time.LocalDate;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.PostExchange;

public interface InternalApiHttpExchangeClient {

    @PostExchange("/auth/signup")
    InternalMemberResponse signUp(@RequestBody InternalSignUpRequest request);

    @PostExchange("/auth/login")
    InternalAuthTokensResponse login(@RequestBody InternalLoginRequest request);

    @PostExchange("/auth/reissue")
    InternalAuthTokensResponse reissue(@RequestBody InternalReissueTokenRequest request);

    @PostExchange("/auth/logout")
    InternalLogoutResponse logout(
        @RequestHeader(name = HttpHeaders.AUTHORIZATION, required = false) String authorizationHeader,
        @RequestBody InternalLogoutRequest request
    );

    @GetExchange("/reports")
    InternalPageResponse<InternalCreditReportSummaryResponse> searchReports(
        @RequestHeader(name = HttpHeaders.AUTHORIZATION, required = false) String authorizationHeader,
        @RequestParam(required = false) String keyword,
        @RequestParam(required = false) Integer grade,
        @RequestParam(required = false) LocalDate issuedFrom,
        @RequestParam(required = false) LocalDate issuedTo,
        @RequestParam(required = false) String sort,
        @RequestParam(required = false) Integer page,
        @RequestParam(required = false) Integer size
    );

    @GetExchange("/reports/{reportId}")
    InternalCreditReportDetailResponse getReportDetail(
        @RequestHeader(name = HttpHeaders.AUTHORIZATION, required = false) String authorizationHeader,
        @PathVariable String reportId
    );

    @GetExchange("/members/{memberId}/report-view-histories")
    InternalPageResponse<InternalReportViewHistoryResponse> searchReportViewHistories(
        @RequestHeader(name = HttpHeaders.AUTHORIZATION, required = false) String authorizationHeader,
        @PathVariable Long memberId,
        @RequestParam(required = false) Integer page,
        @RequestParam(required = false) Integer size
    );
}
