package com.product.credit;

public record CreditReportId(String value) {

    public CreditReportId {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("신용정보 리포트 ID는 비어 있을 수 없습니다.");
        }
    }
}
