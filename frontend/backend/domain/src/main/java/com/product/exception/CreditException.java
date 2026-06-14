package com.product.exception;

public class CreditException extends DomainException {

    public CreditException(ExceptionType exceptionType) {
        super(exceptionType);
    }
}
