package com.product.credit;

import java.time.LocalDate;

public record IssuedDate(LocalDate value) {

    public IssuedDate {
        if (value == null) {
            throw new IllegalArgumentException("발급일자는 필수입니다.");
        }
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
