package com.product.exception;

public class AuthStateException extends IllegalStateException {

    private final ExceptionType exceptionType;

    public AuthStateException(ExceptionType exceptionType) {
        super(exceptionType.message());
        this.exceptionType = exceptionType;
    }

    public ExceptionType exceptionType() {
        return exceptionType;
    }
}
