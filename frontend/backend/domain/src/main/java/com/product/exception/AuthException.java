package com.product.exception;

public class AuthException extends DomainException {

    public AuthException(ExceptionType exceptionType) {
        super(exceptionType);
    }
}
