package com.product.internalapi.controller;

import com.product.internalapi.dto.request.CreditReportSearchRequest;
import com.product.internalapi.dto.response.CreditReportDetailResponse;
import com.product.internalapi.dto.response.CreditReportSummaryResponse;
import com.product.internalapi.dto.response.PageResponse;
import com.product.internalapi.service.InternalCreditReportApiService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.Objects;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/internal/reports")
public class InternalCreditReportController {

    private final InternalCreditReportApiService internalCreditReportApiService;

    public InternalCreditReportController(InternalCreditReportApiService internalCreditReportApiService) {
        this.internalCreditReportApiService = Objects.requireNonNull(internalCreditReportApiService, "internalCreditReportApiService must not be null");
    }

    @GetMapping
    public PageResponse<CreditReportSummaryResponse> search(
        @Valid @ModelAttribute CreditReportSearchRequest request
    ) {
        return internalCreditReportApiService.search(request);
    }

    @GetMapping("/{reportId}")
    public CreditReportDetailResponse getDetail(
        @RequestParam @NotNull Long memberId,
        @PathVariable @NotBlank String reportId
    ) {
        return internalCreditReportApiService.getDetail(memberId, reportId);
    }
}
