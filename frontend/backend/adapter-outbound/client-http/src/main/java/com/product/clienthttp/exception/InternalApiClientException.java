package com.product.clienthttp.exception;

public class InternalApiClientException extends RuntimeException {

    private final int statusCode;

    private final String responseBody;

    public InternalApiClientException(int statusCode, String responseBody) {
        super("internal api request failed. statusCode=" + statusCode);
        this.statusCode = statusCode;
        this.responseBody = responseBody;
    }

    public int statusCode() {
        return statusCode;
    }

    public String responseBody() {
        return responseBody;
    }
}
