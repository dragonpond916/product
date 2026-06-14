package com.product.internalapi.controller;

import com.product.internalapi.dto.request.CreditReportSearchRequest;
import com.product.internalapi.dto.response.CreditReportDetailResponse;
import com.product.internalapi.dto.response.CreditReportSummaryResponse;
import com.product.internalapi.dto.response.PageResponse;
import com.product.internalapi.security.AuthenticatedMembers;
import com.product.internalapi.security.InternalUserPrincipal;
import com.product.internalapi.service.InternalCreditReportApiService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import java.util.Objects;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/reports")
@SecurityRequirement(name = "internalChannelName")
@SecurityRequirement(name = "internalChannelAuth")
@SecurityRequirement(name = "bearerAuth")
public class InternalCreditReportController {

    private final InternalCreditReportApiService internalCreditReportApiService;

    public InternalCreditReportController(InternalCreditReportApiService internalCreditReportApiService) {
        this.internalCreditReportApiService = Objects.requireNonNull(internalCreditReportApiService, "internalCreditReportApiService must not be null");
    }

    @GetMapping
    public PageResponse<CreditReportSummaryResponse> search(
        @AuthenticationPrincipal InternalUserPrincipal principal,
        @Valid @ModelAttribute CreditReportSearchRequest request
    ) {
        Long memberId = AuthenticatedMembers.requireMemberId(principal);
        return internalCreditReportApiService.search(memberId, request);
    }

    @GetMapping("/{reportId}")
    public CreditReportDetailResponse getDetail(
        @AuthenticationPrincipal InternalUserPrincipal principal,
        @PathVariable @NotBlank(message = "리포트 ID는 필수입니다.") String reportId
    ) {
        Long memberId = AuthenticatedMembers.requireMemberId(principal);
        return internalCreditReportApiService.getDetail(memberId, reportId);
    }
}
