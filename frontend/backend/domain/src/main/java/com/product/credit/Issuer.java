package com.product.credit;

import com.product.exception.ExceptionType;
import com.product.validation.CreditAssert;
import java.util.Locale;

public record Issuer(String name) {

    public Issuer {
        name = CreditAssert.requireNotBlank(name, ExceptionType.ISSUER_REQUIRED).trim();
    }

    public boolean contains(String keyword) {
        return name.toLowerCase(Locale.ROOT).contains(keyword);
    }
}
