package com.product.clienthttp.dto.request;

import java.time.LocalDate;

public record InternalCreditReportSearchRequest(
    String keyword,
    Integer grade,
    LocalDate issuedFrom,
    LocalDate issuedTo,
    String sort,
    Integer page,
    Integer size
) {
}
