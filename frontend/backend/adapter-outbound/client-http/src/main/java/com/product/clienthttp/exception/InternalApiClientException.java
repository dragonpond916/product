package com.product.clienthttp.exception;

public class InternalApiClientException extends RuntimeException {

    private final int statusCode;

    private final String responseBody;

    public InternalApiClientException(int statusCode, String responseBody) {
        super("내부 API 요청에 실패했습니다. statusCode=" + statusCode);
        this.statusCode = statusCode;
        this.responseBody = responseBody;
    }

    public InternalApiClientException(int statusCode, String responseBody, Throwable cause) {
        super("내부 API 요청에 실패했습니다. statusCode=" + statusCode, cause);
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
