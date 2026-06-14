package com.product.display.controller;

import com.product.display.dto.request.ReportViewHistorySearchRequest;
import com.product.display.dto.response.PageResponse;
import com.product.display.dto.response.ReportViewHistoryResponse;
import com.product.display.service.DisplayReportViewHistoryApiService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import java.util.Objects;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/me/report-view-histories")
@SecurityRequirement(name = "bearerAuth")
public class DisplayReportViewHistoryController {

    private final DisplayReportViewHistoryApiService displayReportViewHistoryApiService;

    public DisplayReportViewHistoryController(DisplayReportViewHistoryApiService displayReportViewHistoryApiService) {
        this.displayReportViewHistoryApiService = Objects.requireNonNull(displayReportViewHistoryApiService, "displayReportViewHistoryApiService must not be null");
    }

    @GetMapping
    public PageResponse<ReportViewHistoryResponse> searchMyHistories(
        @RequestHeader(name = HttpHeaders.AUTHORIZATION, required = false) String authorizationHeader,
        @Valid @ModelAttribute ReportViewHistorySearchRequest request
    ) {
        return displayReportViewHistoryApiService.searchMyHistories(authorizationHeader, request);
    }
}
