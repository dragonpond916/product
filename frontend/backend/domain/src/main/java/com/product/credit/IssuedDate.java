package com.product.credit;

import java.time.LocalDate;

public record IssuedDate(LocalDate value) {

    public IssuedDate {
        if (value == null) {
            throw new IllegalArgumentException("issued date must not be null");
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
