package com.product.clienthttp;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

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
import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.client.RestClientException;

class HttpExchangeInternalApiClientTest {

    @Test
    void signUpDelegatesRequest() {
        FakeInternalApiHttpExchangeClient httpExchangeClient = new FakeInternalApiHttpExchangeClient();
        HttpExchangeInternalApiClient client = newClient(httpExchangeClient);
        InternalSignUpRequest request = new InternalSignUpRequest("member@example.com", "Password1!");

        InternalMemberResponse response = client.signUp(request);

        assertThat(response).isEqualTo(httpExchangeClient.memberResponse);
        assertThat(httpExchangeClient.signUpRequest).isEqualTo(request);
    }

    @Test
    void loginDelegatesRequest() {
        FakeInternalApiHttpExchangeClient httpExchangeClient = new FakeInternalApiHttpExchangeClient();
        HttpExchangeInternalApiClient client = newClient(httpExchangeClient);
        InternalLoginRequest request = new InternalLoginRequest("member@example.com", "Password1!");

        InternalAuthTokensResponse response = client.login(request);

        assertThat(response).isEqualTo(httpExchangeClient.authTokensResponse);
        assertThat(httpExchangeClient.loginRequest).isEqualTo(request);
    }

    @Test
    void reissueDelegatesRequest() {
        FakeInternalApiHttpExchangeClient httpExchangeClient = new FakeInternalApiHttpExchangeClient();
        HttpExchangeInternalApiClient client = newClient(httpExchangeClient);
        InternalReissueTokenRequest request = new InternalReissueTokenRequest("refresh-token");

        InternalAuthTokensResponse response = client.reissue(request);

        assertThat(response).isEqualTo(httpExchangeClient.authTokensResponse);
        assertThat(httpExchangeClient.reissueRequest).isEqualTo(request);
    }

    @Test
    void logoutDelegatesAuthorizationHeaderAndRequest() {
        FakeInternalApiHttpExchangeClient httpExchangeClient = new FakeInternalApiHttpExchangeClient();
        HttpExchangeInternalApiClient client = newClient(httpExchangeClient);
        InternalLogoutRequest request = new InternalLogoutRequest("refresh-token");

        InternalLogoutResponse response = client.logout("Bearer access-token", request);

        assertThat(response).isEqualTo(httpExchangeClient.logoutResponse);
        assertThat(httpExchangeClient.logoutAuthorizationHeader).isEqualTo("Bearer access-token");
        assertThat(httpExchangeClient.logoutRequest).isEqualTo(request);
    }

    @Test
    void searchReportsDelegatesSearchParameters() {
        FakeInternalApiHttpExchangeClient httpExchangeClient = new FakeInternalApiHttpExchangeClient();
        HttpExchangeInternalApiClient client = newClient(httpExchangeClient);
        InternalCreditReportSearchRequest request = new InternalCreditReportSearchRequest(
            "report",
            3,
            LocalDate.of(2026, 1, 1),
            LocalDate.of(2026, 1, 31),
            "issuedAt,desc",
            1,
            10
        );

        InternalPageResponse<InternalCreditReportSummaryResponse> response = client.searchReports("Bearer access-token", request);

        assertThat(response).isEqualTo(httpExchangeClient.creditReportsResponse);
        assertThat(httpExchangeClient.searchAuthorizationHeader).isEqualTo("Bearer access-token");
        assertThat(httpExchangeClient.searchKeyword).isEqualTo("report");
        assertThat(httpExchangeClient.searchGrade).isEqualTo(3);
        assertThat(httpExchangeClient.searchIssuedFrom).isEqualTo(LocalDate.of(2026, 1, 1));
        assertThat(httpExchangeClient.searchIssuedTo).isEqualTo(LocalDate.of(2026, 1, 31));
        assertThat(httpExchangeClient.searchSort).isEqualTo("issuedAt,desc");
        assertThat(httpExchangeClient.searchPage).isEqualTo(1);
        assertThat(httpExchangeClient.searchSize).isEqualTo(10);
    }

    @Test
    void searchReportsConvertsBlankTextParametersToNull() {
        FakeInternalApiHttpExchangeClient httpExchangeClient = new FakeInternalApiHttpExchangeClient();
        HttpExchangeInternalApiClient client = newClient(httpExchangeClient);
        InternalCreditReportSearchRequest request = new InternalCreditReportSearchRequest(" ", null, null, null, "", null, null);

        client.searchReports(" ", request);

        assertThat(httpExchangeClient.searchAuthorizationHeader).isNull();
        assertThat(httpExchangeClient.searchKeyword).isNull();
        assertThat(httpExchangeClient.searchSort).isNull();
    }

    @Test
    void getReportDetailDelegatesAuthorizationHeaderAndReportId() {
        FakeInternalApiHttpExchangeClient httpExchangeClient = new FakeInternalApiHttpExchangeClient();
        HttpExchangeInternalApiClient client = newClient(httpExchangeClient);

        InternalCreditReportDetailResponse response = client.getReportDetail("Bearer access-token", "CR-001");

        assertThat(response).isEqualTo(httpExchangeClient.creditReportDetailResponse);
        assertThat(httpExchangeClient.detailAuthorizationHeader).isEqualTo("Bearer access-token");
        assertThat(httpExchangeClient.detailReportId).isEqualTo("CR-001");
    }

    @Test
    void searchReportViewHistoriesDelegatesMemberIdAndPaging() {
        FakeInternalApiHttpExchangeClient httpExchangeClient = new FakeInternalApiHttpExchangeClient();
        HttpExchangeInternalApiClient client = newClient(httpExchangeClient);
        InternalReportViewHistorySearchRequest request = new InternalReportViewHistorySearchRequest(2, 20);

        InternalPageResponse<InternalReportViewHistoryResponse> response =
            client.searchReportViewHistories("Bearer access-token", 1L, request);

        assertThat(response).isEqualTo(httpExchangeClient.historiesResponse);
        assertThat(httpExchangeClient.historyAuthorizationHeader).isEqualTo("Bearer access-token");
        assertThat(httpExchangeClient.historyMemberId).isEqualTo(1L);
        assertThat(httpExchangeClient.historyPage).isEqualTo(2);
        assertThat(httpExchangeClient.historySize).isEqualTo(20);
    }

    @Test
    void executeRethrowsInternalApiClientException() {
        FakeInternalApiHttpExchangeClient httpExchangeClient = new FakeInternalApiHttpExchangeClient();
        HttpExchangeInternalApiClient client = newClient(httpExchangeClient);
        InternalApiClientException expectedException = new InternalApiClientException(HttpStatus.UNAUTHORIZED.value(), "인증 실패");
        httpExchangeClient.exception = expectedException;

        assertThatExceptionOfType(InternalApiClientException.class)
            .isThrownBy(() -> client.getReportDetail("Bearer access-token", "CR-001"))
            .isSameAs(expectedException);
    }

    @Test
    void executeConvertsRestClientExceptionToServiceUnavailable() {
        FakeInternalApiHttpExchangeClient httpExchangeClient = new FakeInternalApiHttpExchangeClient();
        HttpExchangeInternalApiClient client = newClient(httpExchangeClient);
        httpExchangeClient.exception = new RestClientException("connection refused");

        assertThatExceptionOfType(InternalApiClientException.class)
            .isThrownBy(() -> client.login(new InternalLoginRequest("member@example.com", "Password1!")))
            .satisfies(exception -> {
                assertThat(exception.statusCode()).isEqualTo(HttpStatus.SERVICE_UNAVAILABLE.value());
                assertThat(exception.getCause()).isInstanceOf(RestClientException.class);
            });
    }

    @Test
    void executeConvertsOpenCircuitBreakerToServiceUnavailable() {
        FakeInternalApiHttpExchangeClient httpExchangeClient = new FakeInternalApiHttpExchangeClient();
        CircuitBreaker circuitBreaker = CircuitBreaker.ofDefaults("internalApiTestOpenCircuit");
        circuitBreaker.transitionToOpenState();
        HttpExchangeInternalApiClient client = new HttpExchangeInternalApiClient(httpExchangeClient, circuitBreaker);

        assertThatExceptionOfType(InternalApiClientException.class)
            .isThrownBy(() -> client.reissue(new InternalReissueTokenRequest("refresh-token")))
            .satisfies(exception -> {
                assertThat(exception.statusCode()).isEqualTo(HttpStatus.SERVICE_UNAVAILABLE.value());
                assertThat(exception.getCause()).isNotNull();
            });
    }

    private HttpExchangeInternalApiClient newClient(FakeInternalApiHttpExchangeClient httpExchangeClient) {
        return new HttpExchangeInternalApiClient(httpExchangeClient, CircuitBreaker.ofDefaults("internalApiTest"));
    }

    private static final class FakeInternalApiHttpExchangeClient implements InternalApiHttpExchangeClient {

        private RuntimeException exception;
        private InternalSignUpRequest signUpRequest;
        private InternalLoginRequest loginRequest;
        private InternalReissueTokenRequest reissueRequest;
        private String logoutAuthorizationHeader;
        private InternalLogoutRequest logoutRequest;
        private String searchAuthorizationHeader;
        private String searchKeyword;
        private Integer searchGrade;
        private LocalDate searchIssuedFrom;
        private LocalDate searchIssuedTo;
        private String searchSort;
        private Integer searchPage;
        private Integer searchSize;
        private String detailAuthorizationHeader;
        private String detailReportId;
        private String historyAuthorizationHeader;
        private Long historyMemberId;
        private Integer historyPage;
        private Integer historySize;

        private final InternalMemberResponse memberResponse = new InternalMemberResponse(
            1L,
            "member@example.com",
            "USER",
            LocalDateTime.of(2026, 6, 14, 10, 0)
        );

        private final InternalAuthTokensResponse authTokensResponse = new InternalAuthTokensResponse(
            "access-token",
            LocalDateTime.of(2026, 6, 14, 10, 30),
            "refresh-token",
            LocalDateTime.of(2026, 6, 15, 10, 0)
        );

        private final InternalLogoutResponse logoutResponse = new InternalLogoutResponse(true);

        private final InternalPageResponse<InternalCreditReportSummaryResponse> creditReportsResponse =
            new InternalPageResponse<>(
                List.of(new InternalCreditReportSummaryResponse(
                    "CR-001",
                    "신용평가 리포트",
                    3,
                    820,
                    "KCB",
                    LocalDate.of(2026, 6, 1)
                )),
                1,
                10,
                1,
                1,
                false
            );

        private final InternalCreditReportDetailResponse creditReportDetailResponse = new InternalCreditReportDetailResponse(
            "CR-001",
            "신용평가 리포트",
            3,
            820,
            12_000_000L,
            BigDecimal.valueOf(33.5),
            0,
            "KCB",
            LocalDate.of(2026, 6, 1),
            "900101-*******"
        );

        private final InternalPageResponse<InternalReportViewHistoryResponse> historiesResponse = new InternalPageResponse<>(
            List.of(new InternalReportViewHistoryResponse(
                1L,
                "CR-001",
                "신용평가 리포트",
                3,
                820,
                "KCB",
                LocalDate.of(2026, 6, 1),
                LocalDateTime.of(2026, 6, 14, 11, 0)
            )),
            2,
            20,
            1,
            1,
            false
        );

        @Override
        public InternalMemberResponse signUp(InternalSignUpRequest request) {
            throwIfNeeded();
            this.signUpRequest = request;
            return memberResponse;
        }

        @Override
        public InternalAuthTokensResponse login(InternalLoginRequest request) {
            throwIfNeeded();
            this.loginRequest = request;
            return authTokensResponse;
        }

        @Override
        public InternalAuthTokensResponse reissue(InternalReissueTokenRequest request) {
            throwIfNeeded();
            this.reissueRequest = request;
            return authTokensResponse;
        }

        @Override
        public InternalLogoutResponse logout(String authorizationHeader, InternalLogoutRequest request) {
            throwIfNeeded();
            this.logoutAuthorizationHeader = authorizationHeader;
            this.logoutRequest = request;
            return logoutResponse;
        }

        @Override
        public InternalPageResponse<InternalCreditReportSummaryResponse> searchReports(
            String authorizationHeader,
            String keyword,
            Integer grade,
            LocalDate issuedFrom,
            LocalDate issuedTo,
            String sort,
            Integer page,
            Integer size
        ) {
            throwIfNeeded();
            this.searchAuthorizationHeader = authorizationHeader;
            this.searchKeyword = keyword;
            this.searchGrade = grade;
            this.searchIssuedFrom = issuedFrom;
            this.searchIssuedTo = issuedTo;
            this.searchSort = sort;
            this.searchPage = page;
            this.searchSize = size;
            return creditReportsResponse;
        }

        @Override
        public InternalCreditReportDetailResponse getReportDetail(String authorizationHeader, String reportId) {
            throwIfNeeded();
            this.detailAuthorizationHeader = authorizationHeader;
            this.detailReportId = reportId;
            return creditReportDetailResponse;
        }

        @Override
        public InternalPageResponse<InternalReportViewHistoryResponse> searchReportViewHistories(
            String authorizationHeader,
            Long memberId,
            Integer page,
            Integer size
        ) {
            throwIfNeeded();
            this.historyAuthorizationHeader = authorizationHeader;
            this.historyMemberId = memberId;
            this.historyPage = page;
            this.historySize = size;
            return historiesResponse;
        }

        private void throwIfNeeded() {
            if (exception != null) {
                throw exception;
            }
        }
    }
}
