package com.product.internalapi.dto.request;

import com.product.type.ReportSortType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;

public record CreditReportSearchRequest(
    String keyword,
    @Min(value = 1, message = "신용등급은 1등급 이상이어야 합니다.")
    @Max(value = 10, message = "신용등급은 10등급 이하이어야 합니다.")
    Integer grade,
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    LocalDate issuedFrom,
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    LocalDate issuedTo,
    ReportSortType sort,
    @Min(value = 1, message = "페이지 번호는 1 이상이어야 합니다.")
    Integer page,
    @Min(value = 1, message = "페이지 크기는 1 이상이어야 합니다.")
    @Max(value = 100, message = "페이지 크기는 100 이하이어야 합니다.")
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
