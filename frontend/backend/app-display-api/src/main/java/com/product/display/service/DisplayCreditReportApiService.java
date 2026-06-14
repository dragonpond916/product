package com.product.display.service;

import com.product.clienthttp.InternalApiClient;
import com.product.clienthttp.dto.request.InternalCreditReportSearchRequest;
import com.product.clienthttp.dto.response.InternalCreditReportDetailResponse;
import com.product.clienthttp.dto.response.InternalCreditReportSummaryResponse;
import com.product.clienthttp.dto.response.InternalPageResponse;
import com.product.display.auth.AuthorizationHeaderResolver;
import com.product.display.dto.request.CreditReportSearchRequest;
import com.product.display.dto.response.CreditReportDetailResponse;
import com.product.display.dto.response.CreditReportSummaryResponse;
import com.product.display.dto.response.PageResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Service;

@Service
public class DisplayCreditReportApiService {

    private final InternalApiClient internalApiClient;
    private final AuthorizationHeaderResolver authorizationHeaderResolver;

    public DisplayCreditReportApiService(
        InternalApiClient internalApiClient,
        AuthorizationHeaderResolver authorizationHeaderResolver
    ) {
        this.internalApiClient = Objects.requireNonNull(internalApiClient, "internalApiClient must not be null");
        this.authorizationHeaderResolver = Objects.requireNonNull(authorizationHeaderResolver, "authorizationHeaderResolver must not be null");
    }

    public PageResponse<CreditReportSummaryResponse> search(
        String authorizationHeader,
        CreditReportSearchRequest request
    ) {
        String resolvedAuthorizationHeader = authorizationHeaderResolver.requireAuthorizationHeader(authorizationHeader);
        InternalPageResponse<InternalCreditReportSummaryResponse> response = internalApiClient.searchReports(
            resolvedAuthorizationHeader,
            new InternalCreditReportSearchRequest(
                request.keyword(),
                request.grade(),
                request.issuedFrom(),
                request.issuedTo(),
                request.sort(),
                request.page(),
                request.size()
            )
        );

        return toSummaryPageResponse(response);
    }

    public CreditReportDetailResponse getDetail(String authorizationHeader, String reportId) {
        String resolvedAuthorizationHeader = authorizationHeaderResolver.requireAuthorizationHeader(authorizationHeader);
        return toDetailResponse(internalApiClient.getReportDetail(resolvedAuthorizationHeader, reportId));
    }

    private PageResponse<CreditReportSummaryResponse> toSummaryPageResponse(
        InternalPageResponse<InternalCreditReportSummaryResponse> response
    ) {
        List<CreditReportSummaryResponse> content = new ArrayList<>();

        for (InternalCreditReportSummaryResponse item : response.content()) {
            content.add(new CreditReportSummaryResponse(
                item.reportId(),
                item.title(),
                item.creditGrade(),
                item.creditScore(),
                item.issuerName(),
                item.issuedAt()
            ));
        }

        return new PageResponse<>(
            content,
            response.page(),
            response.size(),
            response.totalElements(),
            response.totalPages(),
            response.hasNext()
        );
    }

    private CreditReportDetailResponse toDetailResponse(InternalCreditReportDetailResponse response) {
        return new CreditReportDetailResponse(
            response.reportId(),
            response.title(),
            response.creditGrade(),
            response.creditScore(),
            response.totalDebtAmount(),
            response.creditCardLimitUsageRate(),
            response.recentDelinquencyCount(),
            response.issuerName(),
            response.issuedAt(),
            response.maskedPersonalIdentifier(),
            scoreDescription(response.creditScore()),
            riskComment(response.creditGrade())
        );
    }

    private String scoreDescription(int creditScore) {
        if (creditScore >= 850) {
            return "우수한 상환 이력과 낮은 연체 위험이 확인됩니다.";
        }

        if (creditScore >= 700) {
            return "전반적으로 안정적인 신용 상태입니다.";
        }

        if (creditScore >= 550) {
            return "일부 지표에서 변동성이 있어 추적이 필요합니다.";
        }

        return "최근 거래 안정성 개선 여부를 확인해야 합니다.";
    }

    private String riskComment(int creditGrade) {
        if (creditGrade <= 3) {
            return "낮은 위험군";
        }

        if (creditGrade <= 7) {
            return "보통 위험군";
        }

        return "주의 위험군";
    }
}
