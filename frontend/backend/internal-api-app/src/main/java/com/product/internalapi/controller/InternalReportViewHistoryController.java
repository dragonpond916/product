package com.product.internalapi.controller;

import com.product.internalapi.dto.request.RecordReportViewHistoryRequest;
import com.product.internalapi.dto.request.ReportViewHistorySearchRequest;
import com.product.internalapi.dto.response.PageResponse;
import com.product.internalapi.dto.response.ReportViewHistoryResponse;
import com.product.internalapi.service.InternalReportViewHistoryApiService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.Objects;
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
@RequestMapping("/internal")
public class InternalReportViewHistoryController {

    private final InternalReportViewHistoryApiService internalReportViewHistoryApiService;

    public InternalReportViewHistoryController(
        InternalReportViewHistoryApiService internalReportViewHistoryApiService
    ) {
        this.internalReportViewHistoryApiService = Objects.requireNonNull(internalReportViewHistoryApiService, "internalReportViewHistoryApiService must not be null");
    }

    @PostMapping("/report-view-histories")
    public ReportViewHistoryResponse record(
        @Valid @RequestBody RecordReportViewHistoryRequest request
    ) {
        return internalReportViewHistoryApiService.record(request);
    }

    @GetMapping("/members/{memberId}/report-view-histories")
    public PageResponse<ReportViewHistoryResponse> searchByMemberId(
        @PathVariable @NotNull Long memberId,
        @Valid @ModelAttribute ReportViewHistorySearchRequest request
    ) {
        return internalReportViewHistoryApiService.searchByMemberId(memberId, request);
    }
}
