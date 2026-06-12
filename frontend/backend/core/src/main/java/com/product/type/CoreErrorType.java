package com.product.type;

public enum CoreErrorType {
    DUPLICATED_EMAIL("email already exists"),
    MEMBER_NOT_FOUND("member not found"),
    MEMBER_ID_REQUIRED("persisted member id is required"),
    PASSWORD_MISMATCH("password does not match"),
    REFRESH_TOKEN_NOT_FOUND("refresh token not found"),
    REFRESH_TOKEN_UNUSABLE("refresh token is expired or revoked"),
    FORBIDDEN_TOKEN_ACCESS("refresh token does not belong to member"),
    CREDIT_REPORT_NOT_FOUND("credit report not found");

    private final String message;

    CoreErrorType(String message) {
        this.message = message;
    }

    public String message() {
        return message;
    }
}
