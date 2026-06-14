package com.product.exception;

public class HistoryException extends DomainException {

    public HistoryException(ExceptionType exceptionType) {
        super(exceptionType);
    }
}
