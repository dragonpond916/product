package com.product.clienthttp;

import com.product.clienthttp.config.InternalApiProperties;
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
import java.net.URI;
import java.util.Objects;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.util.StringUtils;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.util.UriBuilder;
import reactor.core.publisher.Mono;

public class WebClientInternalApiClient implements InternalApiClient {

    private static final String INTERNAL_CHANNEL_HEADER = "X-Internal-Channel";
    private static final String INTERNAL_AUTHORIZATION_HEADER = "X-Internal-Authorization";
    private static final ParameterizedTypeReference<InternalPageResponse<InternalCreditReportSummaryResponse>> REPORT_PAGE_TYPE =
        new ParameterizedTypeReference<>() {
        };
    private static final ParameterizedTypeReference<InternalPageResponse<InternalReportViewHistoryResponse>> HISTORY_PAGE_TYPE =
        new ParameterizedTypeReference<>() {
        };

    private final WebClient webClient;

    public WebClientInternalApiClient(
        WebClient.Builder webClientBuilder,
        InternalApiProperties properties
    ) {
        Objects.requireNonNull(properties, "properties must not be null");
        this.webClient = Objects.requireNonNull(webClientBuilder, "webClientBuilder must not be null")
            .baseUrl(properties.getBaseUrl())
            .defaultHeader(INTERNAL_CHANNEL_HEADER, properties.getChannel())
            .defaultHeader(INTERNAL_AUTHORIZATION_HEADER, properties.getAuthKey())
            .build();
    }

    @Override
    public InternalMemberResponse signUp(InternalSignUpRequest request) {
        return post("/auth/signup", request, InternalMemberResponse.class);
    }

    @Override
    public InternalAuthTokensResponse login(InternalLoginRequest request) {
        return post("/auth/login", request, InternalAuthTokensResponse.class);
    }

    @Override
    public InternalAuthTokensResponse reissue(InternalReissueTokenRequest request) {
        return post("/auth/reissue", request, InternalAuthTokensResponse.class);
    }

    @Override
    public InternalLogoutResponse logout(String authorizationHeader, InternalLogoutRequest request) {
        return postWithAuthorization("/auth/logout", authorizationHeader, request, InternalLogoutResponse.class);
    }

    @Override
    public InternalPageResponse<InternalCreditReportSummaryResponse> searchReports(
        String authorizationHeader,
        InternalCreditReportSearchRequest request
    ) {
        return webClient.get()
            .uri(uriBuilder -> reportSearchUri(uriBuilder, request))
            .headers(headers -> setAuthorization(headers, authorizationHeader))
            .retrieve()
            .onStatus(HttpStatusCode::isError, this::toException)
            .bodyToMono(REPORT_PAGE_TYPE)
            .block();
    }

    @Override
    public InternalCreditReportDetailResponse getReportDetail(String authorizationHeader, String reportId) {
        return webClient.get()
            .uri("/reports/{reportId}", reportId)
            .headers(headers -> setAuthorization(headers, authorizationHeader))
            .retrieve()
            .onStatus(HttpStatusCode::isError, this::toException)
            .bodyToMono(InternalCreditReportDetailResponse.class)
            .block();
    }

    @Override
    public InternalPageResponse<InternalReportViewHistoryResponse> searchReportViewHistories(
        String authorizationHeader,
        Long memberId,
        InternalReportViewHistorySearchRequest request
    ) {
        return webClient.get()
            .uri(uriBuilder -> historySearchUri(uriBuilder, memberId, request))
            .headers(headers -> setAuthorization(headers, authorizationHeader))
            .retrieve()
            .onStatus(HttpStatusCode::isError, this::toException)
            .bodyToMono(HISTORY_PAGE_TYPE)
            .block();
    }

    private <T> T post(String uri, Object request, Class<T> responseType) {
        return webClient.post()
            .uri(uri)
            .bodyValue(request)
            .retrieve()
            .onStatus(HttpStatusCode::isError, this::toException)
            .bodyToMono(responseType)
            .block();
    }

    private <T> T postWithAuthorization(
        String uri,
        String authorizationHeader,
        Object request,
        Class<T> responseType
    ) {
        return webClient.post()
            .uri(uri)
            .headers(headers -> setAuthorization(headers, authorizationHeader))
            .bodyValue(request)
            .retrieve()
            .onStatus(HttpStatusCode::isError, this::toException)
            .bodyToMono(responseType)
            .block();
    }

    private URI reportSearchUri(UriBuilder uriBuilder, InternalCreditReportSearchRequest request) {
        UriBuilder builder = uriBuilder.path("/reports");
        addQueryParam(builder, "keyword", request.keyword());
        addQueryParam(builder, "grade", request.grade());
        addQueryParam(builder, "issuedFrom", request.issuedFrom());
        addQueryParam(builder, "issuedTo", request.issuedTo());
        addQueryParam(builder, "sort", request.sort());
        addQueryParam(builder, "page", request.page());
        addQueryParam(builder, "size", request.size());
        return builder.build();
    }

    private URI historySearchUri(
        UriBuilder uriBuilder,
        Long memberId,
        InternalReportViewHistorySearchRequest request
    ) {
        UriBuilder builder = uriBuilder.path("/members/{memberId}/report-view-histories");
        addQueryParam(builder, "page", request.page());
        addQueryParam(builder, "size", request.size());
        return builder.build(memberId);
    }

    private void addQueryParam(UriBuilder builder, String name, Object value) {
        if (value == null) {
            return;
        }

        if (value instanceof String stringValue && !StringUtils.hasText(stringValue)) {
            return;
        }

        builder.queryParam(name, value);
    }

    private void setAuthorization(HttpHeaders headers, String authorizationHeader) {
        if (StringUtils.hasText(authorizationHeader)) {
            headers.set(HttpHeaders.AUTHORIZATION, authorizationHeader);
        }
    }

    private Mono<InternalApiClientException> toException(org.springframework.web.reactive.function.client.ClientResponse response) {
        return response.bodyToMono(String.class)
            .defaultIfEmpty("")
            .map(body -> new InternalApiClientException(response.statusCode().value(), body));
    }
}
