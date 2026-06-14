package com.product.exception;

public enum ExceptionType {
    AUTH_TOKEN_REQUIRED("인증 토큰은 비어 있을 수 없습니다."),
    TOKEN_ISSUED_AT_REQUIRED("토큰 발급일시는 필수입니다."),
    TOKEN_EXPIRY_AFTER_ISSUED_AT_REQUIRED("토큰 만료일시는 발급일시 이후여야 합니다."),
    REFRESH_TOKEN_ID_POSITIVE("리프레시 토큰 ID는 양수여야 합니다."),
    TOKEN_HASH_REQUIRED("토큰 해시는 비어 있을 수 없습니다."),
    REFRESH_TOKEN_MEMBER_ID_REQUIRED("회원 ID는 필수입니다."),
    REFRESH_TOKEN_HASH_REQUIRED("토큰 해시는 필수입니다."),
    REFRESH_TOKEN_EXPIRES_AT_REQUIRED("리프레시 토큰 만료일시는 필수입니다."),
    REFRESH_TOKEN_CREATED_AT_REQUIRED("리프레시 토큰 생성일시는 필수입니다."),
    REFRESH_TOKEN_EXPIRES_AFTER_CREATED_AT_REQUIRED("리프레시 토큰 만료일시는 생성일시 이후여야 합니다."),
    REFRESH_TOKEN_UNUSABLE("사용할 수 없는 리프레시 토큰입니다."),
    REFRESH_TOKEN_USED_AT_REQUIRED("리프레시 토큰 사용일시는 필수입니다."),
    REFRESH_TOKEN_REVOKED_AT_REQUIRED("리프레시 토큰 폐기일시는 필수입니다."),
    CURRENT_TIME_REQUIRED("현재 일시는 필수입니다."),

    CREDIT_REPORT_ID_REQUIRED("신용정보 리포트 ID는 비어 있을 수 없습니다."),
    CREDIT_REPORT_MEMBER_ID_REQUIRED("회원 ID는 필수입니다."),
    CREDIT_REPORT_TITLE_REQUIRED("신용정보 리포트 제목은 비어 있을 수 없습니다."),
    CREDIT_GRADE_REQUIRED("신용등급은 필수입니다."),
    CREDIT_GRADE_OUT_OF_RANGE("신용등급은 1등급 이상 10등급 이하이어야 합니다."),
    CREDIT_SCORE_REQUIRED("신용점수는 필수입니다."),
    CREDIT_SCORE_OUT_OF_RANGE("신용점수는 0점 이상 1000점 이하이어야 합니다."),
    TOTAL_DEBT_AMOUNT_REQUIRED("총 부채 금액은 필수입니다."),
    TOTAL_DEBT_AMOUNT_NEGATIVE("총 부채 금액은 0 이상이어야 합니다."),
    CREDIT_CARD_LIMIT_USAGE_RATE_REQUIRED("카드 한도 사용률은 필수입니다."),
    CREDIT_CARD_LIMIT_USAGE_RATE_OUT_OF_RANGE("카드 한도 사용률은 0 이상 100 이하이어야 합니다."),
    RECENT_DELINQUENCY_COUNT_REQUIRED("최근 연체 건수는 필수입니다."),
    RECENT_DELINQUENCY_COUNT_NEGATIVE("최근 연체 건수는 0 이상이어야 합니다."),
    ISSUER_REQUIRED("발급기관명은 비어 있을 수 없습니다."),
    ISSUED_DATE_REQUIRED("발급일자는 필수입니다."),
    PERSONAL_IDENTIFIER_REQUIRED("개인 식별정보는 비어 있을 수 없습니다."),
    MASKED_PERSONAL_IDENTIFIER_REQUIRED("마스킹된 개인 식별정보는 비어 있을 수 없습니다."),
    CREDIT_REPORT_CREATED_AT_REQUIRED("리포트 생성일시는 필수입니다."),
    CREDIT_REPORT_UPDATED_AT_REQUIRED("리포트 수정일시는 필수입니다."),

    REPORT_VIEW_HISTORY_ID_POSITIVE("조회이력 ID는 양수여야 합니다."),
    REPORT_VIEW_HISTORY_MEMBER_ID_REQUIRED("회원 ID는 필수입니다."),
    REPORT_VIEW_HISTORY_REPORT_ID_REQUIRED("리포트 ID는 필수입니다."),
    REPORT_VIEW_HISTORY_VIEWED_AT_REQUIRED("조회일시는 필수입니다."),

    MEMBER_ID_POSITIVE("회원 ID는 양수여야 합니다."),
    EMAIL_REQUIRED("이메일은 필수입니다."),
    EMAIL_FORMAT_INVALID("이메일 형식이 올바르지 않습니다."),
    PASSWORD_POLICY_VIOLATION("비밀번호는 8자 이상이며 영문, 숫자, 특수문자를 모두 포함해야 합니다."),
    PASSWORD_HASH_REQUIRED("비밀번호 해시는 비어 있을 수 없습니다."),
    MEMBER_ROLE_REQUIRED("회원 권한은 필수입니다."),
    MEMBER_CREATED_AT_REQUIRED("회원 생성일시는 필수입니다."),
    MEMBER_UPDATED_AT_REQUIRED("회원 수정일시는 필수입니다."),
    NEW_PASSWORD_HASH_REQUIRED("새 비밀번호 해시는 필수입니다."),
    PASSWORD_CHANGED_AT_REQUIRED("비밀번호 변경일시는 필수입니다.");

    private final String message;

    ExceptionType(String message) {
        this.message = message;
    }

    public String message() {
        return message;
    }
}
