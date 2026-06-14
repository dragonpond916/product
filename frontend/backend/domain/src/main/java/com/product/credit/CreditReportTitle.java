package com.product.credit;

import java.util.Locale;

public record CreditReportTitle(String value) {

    public CreditReportTitle {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("신용정보 리포트 제목은 비어 있을 수 없습니다.");
        }

        value = value.trim();
    }

    public boolean contains(String keyword) {
        return value.toLowerCase(Locale.ROOT).contains(keyword);
    }
}
