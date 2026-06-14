package com.product.internalapi.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public record ReportViewHistorySearchRequest(
    @Min(1)
    Integer page,
    @Min(1)
    @Max(100)
    Integer size
) {

    private static final int DEFAULT_PAGE = 1;
    private static final int DEFAULT_SIZE = 10;

    public int pageOrDefault() {
        if (page == null) {
            return DEFAULT_PAGE;
        }

        return page;
    }

    public int sizeOrDefault() {
        if (size == null) {
            return DEFAULT_SIZE;
        }

        return size;
    }
}
