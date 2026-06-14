package com.product.exception;

import com.product.type.CoreErrorType;

public class CoreException extends RuntimeException {

    private final CoreErrorType errorType;

    public CoreException(CoreErrorType errorType) {
        super(errorType.message());
        this.errorType = errorType;
    }

    public CoreErrorType errorType() {
        return errorType;
    }
}
