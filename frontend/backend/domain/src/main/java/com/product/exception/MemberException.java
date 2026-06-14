package com.product.exception;

public class MemberException extends DomainException {

    public MemberException(ExceptionType exceptionType) {
        super(exceptionType);
    }
}
