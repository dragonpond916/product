package com.product.internalapi.controller;

import com.product.internalapi.dto.request.RecordReportViewHistoryRequest;
import com.product.internalapi.dto.request.ReportViewHistorySearchRequest;
import com.product.internalapi.dto.response.PageResponse;
import com.product.internalapi.dto.response.ReportViewHistoryResponse;
import com.product.internalapi.security.AuthenticatedMembers;
import com.product.internalapi.security.InternalUserPrincipal;
import com.product.internalapi.service.InternalReportViewHistoryApiService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.Objects;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping
@SecurityRequirement(name = "internalChannelName")
@SecurityRequirement(name = "internalChannelAuth")
@SecurityRequirement(name = "bearerAuth")
public class InternalReportViewHistoryController {

    private final InternalReportViewHistoryApiService internalReportViewHistoryApiService;

    public InternalReportViewHistoryController(
        InternalReportViewHistoryApiService internalReportViewHistoryApiService
    ) {
        this.internalReportViewHistoryApiService = Objects.requireNonNull(internalReportViewHistoryApiService, "internalReportViewHistoryApiService must not be null");
    }

    @PostMapping("/report-view-histories")
    public ReportViewHistoryResponse record(
        @AuthenticationPrincipal InternalUserPrincipal principal,
        @Valid @RequestBody RecordReportViewHistoryRequest request
    ) {
        Long memberId = AuthenticatedMembers.requireMemberId(principal);
        return internalReportViewHistoryApiService.record(memberId, request);
    }

    @GetMapping("/members/{memberId}/report-view-histories")
    public PageResponse<ReportViewHistoryResponse> searchByMemberId(
        @AuthenticationPrincipal InternalUserPrincipal principal,
        @PathVariable @NotNull(message = "회원 ID는 필수입니다.") Long memberId,
        @Valid @ModelAttribute ReportViewHistorySearchRequest request
    ) {
        AuthenticatedMembers.requireSameMember(memberId, principal);
        return internalReportViewHistoryApiService.searchByMemberId(memberId, request);
    }
}
