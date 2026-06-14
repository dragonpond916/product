package com.product.display.dto.request;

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
    String sort,
    @Min(1)
    Integer page,
    @Min(1)
    @Max(100)
    Integer size
) {
}
