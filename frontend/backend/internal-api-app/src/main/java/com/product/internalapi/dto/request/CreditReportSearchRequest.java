package com.product.internalapi.dto.request;

import com.product.type.ReportSortType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;

public record CreditReportSearchRequest(
    String keyword,
    @Min(1)
    @Max(10)
    Integer grade,
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    LocalDate issuedFrom,
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    LocalDate issuedTo,
    ReportSortType sort,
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
