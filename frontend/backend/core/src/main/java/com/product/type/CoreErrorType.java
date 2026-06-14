package com.product.type;

public enum CoreErrorType {
    DUPLICATED_EMAIL("이미 가입된 이메일입니다."),
    MEMBER_NOT_FOUND("회원을 찾을 수 없습니다."),
    MEMBER_ID_REQUIRED("저장된 회원 ID가 필요합니다."),
    PASSWORD_MISMATCH("비밀번호가 일치하지 않습니다."),
    REFRESH_TOKEN_NOT_FOUND("리프레시 토큰을 찾을 수 없습니다."),
    REFRESH_TOKEN_UNUSABLE("리프레시 토큰이 만료되었거나 폐기되었습니다."),
    FORBIDDEN_TOKEN_ACCESS("해당 회원의 리프레시 토큰이 아닙니다."),
    CREDIT_REPORT_NOT_FOUND("신용정보 리포트를 찾을 수 없습니다.");

    private final String message;

    CoreErrorType(String message) {
        this.message = message;
    }

    public String message() {
        return message;
    }
}
