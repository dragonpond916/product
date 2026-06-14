package com.product.credit;

import com.product.exception.ExceptionType;
import com.product.validation.CreditAssert;

public record CreditReportId(String value) {

    public CreditReportId {
        value = CreditAssert.requireNotBlank(value, ExceptionType.CREDIT_REPORT_ID_REQUIRED);
    }
}
