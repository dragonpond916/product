package com.product.display.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public record ReportViewHistorySearchRequest(
    @Min(1)
    Integer page,
    @Min(1)
    @Max(100)
    Integer size
) {
}
