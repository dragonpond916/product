package com.product.credit;

import com.product.exception.ExceptionType;
import com.product.validation.CreditAssert;
import java.util.Locale;

public record CreditReportTitle(String value) {

    public CreditReportTitle {
        value = CreditAssert.requireNotBlank(value, ExceptionType.CREDIT_REPORT_TITLE_REQUIRED).trim();
    }

    public boolean contains(String keyword) {
        return value.toLowerCase(Locale.ROOT).contains(keyword);
    }
}
