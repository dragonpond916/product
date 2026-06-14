package com.product.display.controller;

import com.product.display.dto.request.CreditReportSearchRequest;
import com.product.display.dto.response.CreditReportDetailResponse;
import com.product.display.dto.response.CreditReportSummaryResponse;
import com.product.display.dto.response.PageResponse;
import com.product.display.service.DisplayCreditReportApiService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import java.util.Objects;
import org.springframework.http.HttpHeaders;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/api/reports")
@SecurityRequirement(name = "bearerAuth")
public class DisplayCreditReportController {

    private final DisplayCreditReportApiService displayCreditReportApiService;

    public DisplayCreditReportController(DisplayCreditReportApiService displayCreditReportApiService) {
        this.displayCreditReportApiService = Objects.requireNonNull(displayCreditReportApiService, "displayCreditReportApiService must not be null");
    }

    @GetMapping
    public PageResponse<CreditReportSummaryResponse> search(
        @RequestHeader(name = HttpHeaders.AUTHORIZATION, required = false) String authorizationHeader,
        @Valid @ModelAttribute CreditReportSearchRequest request
    ) {
        return displayCreditReportApiService.search(authorizationHeader, request);
    }

    @GetMapping("/{reportId}")
    public CreditReportDetailResponse getDetail(
        @RequestHeader(name = HttpHeaders.AUTHORIZATION, required = false) String authorizationHeader,
        @PathVariable @NotBlank(message = "리포트 ID는 필수입니다.") String reportId
    ) {
        return displayCreditReportApiService.getDetail(authorizationHeader, reportId);
    }
}
