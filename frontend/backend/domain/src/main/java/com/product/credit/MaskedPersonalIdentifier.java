package com.product.credit;

public record MaskedPersonalIdentifier(String value) {

    public MaskedPersonalIdentifier {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("마스킹된 개인 식별정보는 비어 있을 수 없습니다.");
        }
    }
}
