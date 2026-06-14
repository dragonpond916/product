package com.product.internalapi.dto.request;

import jakarta.validation.constraints.NotBlank;

public record RecordReportViewHistoryRequest(
    @NotBlank(message = "리포트 ID는 필수입니다.")
    String reportId
) {
}
