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
import com.product.clienthttp.exception.InternalApiClientException;
import io.github.resilience4j.circuitbreaker.CallNotPermittedException;
import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import java.util.Objects;
import java.util.function.Supplier;
import org.springframework.http.HttpStatus;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestClientException;

public class HttpExchangeInternalApiClient implements InternalApiClient {

    private final InternalApiHttpExchangeClient httpExchangeClient;
    private final CircuitBreaker circuitBreaker;

    public HttpExchangeInternalApiClient(
        InternalApiHttpExchangeClient httpExchangeClient,
        CircuitBreaker circuitBreaker
    ) {
        this.httpExchangeClient = Objects.requireNonNull(httpExchangeClient, "httpExchangeClient must not be null");
        this.circuitBreaker = Objects.requireNonNull(circuitBreaker, "circuitBreaker must not be null");
    }

    @Override
    public InternalMemberResponse signUp(InternalSignUpRequest request) {
        return execute(() -> httpExchangeClient.signUp(request));
    }

    @Override
    public InternalAuthTokensResponse login(InternalLoginRequest request) {
        return execute(() -> httpExchangeClient.login(request));
    }

    @Override
    public InternalAuthTokensResponse reissue(InternalReissueTokenRequest request) {
        return execute(() -> httpExchangeClient.reissue(request));
    }

    @Override
    public InternalLogoutResponse logout(String authorizationHeader, InternalLogoutRequest request) {
        return execute(() -> httpExchangeClient.logout(authorizationHeaderOrNull(authorizationHeader), request));
    }

    @Override
    public InternalPageResponse<InternalCreditReportSummaryResponse> searchReports(
        String authorizationHeader,
        InternalCreditReportSearchRequest request
    ) {
        return execute(() -> httpExchangeClient.searchReports(
            authorizationHeaderOrNull(authorizationHeader),
            textOrNull(request.keyword()),
            request.grade(),
            request.issuedFrom(),
            request.issuedTo(),
            textOrNull(request.sort()),
            request.page(),
            request.size()
        ));
    }

    @Override
    public InternalCreditReportDetailResponse getReportDetail(String authorizationHeader, String reportId) {
        return execute(() -> httpExchangeClient.getReportDetail(authorizationHeaderOrNull(authorizationHeader), reportId));
    }

    @Override
    public InternalPageResponse<InternalReportViewHistoryResponse> searchReportViewHistories(
        String authorizationHeader,
        Long memberId,
        InternalReportViewHistorySearchRequest request
    ) {
        return execute(() -> httpExchangeClient.searchReportViewHistories(
            authorizationHeaderOrNull(authorizationHeader),
            memberId,
            request.page(),
            request.size()
        ));
    }

    private <T> T execute(Supplier<T> request) {
        try {
            return circuitBreaker.executeSupplier(request);
        } catch (InternalApiClientException exception) {
            throw exception;
        } catch (CallNotPermittedException | RestClientException exception) {
            throw new InternalApiClientException(
                HttpStatus.SERVICE_UNAVAILABLE.value(),
                "",
                exception
            );
        }
    }

    private String authorizationHeaderOrNull(String authorizationHeader) {
        return textOrNull(authorizationHeader);
    }

    private String textOrNull(String value) {
        if (!StringUtils.hasText(value)) {
            return null;
        }

        return value;
    }
}
