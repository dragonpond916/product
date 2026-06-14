package com.product.credit;

import com.product.exception.ExceptionType;
import com.product.validation.CreditAssert;
import java.time.LocalDate;

public record IssuedDate(LocalDate value) {

    public IssuedDate {
        value = CreditAssert.requireNotNull(value, ExceptionType.ISSUED_DATE_REQUIRED);
    }

    public boolean isBetween(LocalDate from, LocalDate to) {
        if (from != null && value.isBefore(from)) {
            return false;
        }

        if (to != null && value.isAfter(to)) {
            return false;
        }

        return true;
    }
}
