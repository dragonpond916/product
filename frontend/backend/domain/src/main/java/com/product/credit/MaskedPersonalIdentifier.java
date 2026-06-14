package com.product.credit;

import com.product.exception.ExceptionType;
import com.product.validation.CreditAssert;

public record MaskedPersonalIdentifier(String value) {

    public MaskedPersonalIdentifier {
        value = CreditAssert.requireNotBlank(value, ExceptionType.MASKED_PERSONAL_IDENTIFIER_REQUIRED);
    }
}
