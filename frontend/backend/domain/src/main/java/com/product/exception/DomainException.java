package com.product.exception;

public abstract class DomainException extends IllegalArgumentException {

    private final ExceptionType exceptionType;

    protected DomainException(ExceptionType exceptionType) {
        super(exceptionType.message());
        this.exceptionType = exceptionType;
    }

    public ExceptionType exceptionType() {
        return exceptionType;
    }
}
