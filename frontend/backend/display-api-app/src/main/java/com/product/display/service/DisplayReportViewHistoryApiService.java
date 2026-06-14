package com.product.display.service;

import com.product.clienthttp.InternalApiClient;
import com.product.clienthttp.dto.request.InternalReportViewHistorySearchRequest;
import com.product.clienthttp.dto.response.InternalPageResponse;
import com.product.clienthttp.dto.response.InternalReportViewHistoryResponse;
import com.product.display.auth.AuthorizationHeaderResolver;
import com.product.display.auth.DisplayTokenParser;
import com.product.display.auth.DisplayTokenPrincipal;
import com.product.display.dto.request.ReportViewHistorySearchRequest;
import com.product.display.dto.response.PageResponse;
import com.product.display.dto.response.ReportViewHistoryResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Service;

@Service
public class DisplayReportViewHistoryApiService {

    private final InternalApiClient internalApiClient;
    private final AuthorizationHeaderResolver authorizationHeaderResolver;
    private final DisplayTokenParser displayTokenParser;

    public DisplayReportViewHistoryApiService(
        InternalApiClient internalApiClient,
        AuthorizationHeaderResolver authorizationHeaderResolver,
        DisplayTokenParser displayTokenParser
    ) {
        this.internalApiClient = Objects.requireNonNull(internalApiClient, "internalApiClient must not be null");
        this.authorizationHeaderResolver = Objects.requireNonNull(authorizationHeaderResolver, "authorizationHeaderResolver must not be null");
        this.displayTokenParser = Objects.requireNonNull(displayTokenParser, "displayTokenParser must not be null");
    }

    public PageResponse<ReportViewHistoryResponse> searchMyHistories(
        String authorizationHeader,
        ReportViewHistorySearchRequest request
    ) {
        String resolvedAuthorizationHeader = authorizationHeaderResolver.requireAuthorizationHeader(authorizationHeader);
        DisplayTokenPrincipal principal = displayTokenParser.parse(
            authorizationHeaderResolver.requireAccessToken(authorizationHeader)
        );
        InternalPageResponse<InternalReportViewHistoryResponse> response = internalApiClient.searchReportViewHistories(
            resolvedAuthorizationHeader,
            principal.memberId(),
            new InternalReportViewHistorySearchRequest(request.page(), request.size())
        );

        return toPageResponse(response);
    }

    private PageResponse<ReportViewHistoryResponse> toPageResponse(
        InternalPageResponse<InternalReportViewHistoryResponse> response
    ) {
        List<ReportViewHistoryResponse> content = new ArrayList<>();

        for (InternalReportViewHistoryResponse item : response.content()) {
            content.add(new ReportViewHistoryResponse(
                String.valueOf(item.historyId()),
                item.reportId(),
                item.title(),
                item.creditGrade(),
                item.creditScore(),
                item.issuerName(),
                item.issuedAt(),
                item.viewedAt()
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
}
