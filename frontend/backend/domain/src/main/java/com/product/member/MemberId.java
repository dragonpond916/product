package com.product.member;

import com.product.exception.ExceptionType;
import com.product.validation.MemberAssert;

public record MemberId(Long value) {

    public MemberId {
        value = MemberAssert.requirePositive(value, ExceptionType.MEMBER_ID_POSITIVE);
    }
}
