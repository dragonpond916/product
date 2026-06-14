package com.product.internalapi.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RecordReportViewHistoryRequest(
    @NotNull
    Long memberId,
    @NotBlank
    String reportId
) {
}
