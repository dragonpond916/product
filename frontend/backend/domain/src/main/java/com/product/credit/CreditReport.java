package com.product.credit;

import com.product.exception.ExceptionType;
import com.product.member.MemberId;
import com.product.validation.CreditAssert;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Locale;

public class CreditReport {

    private final CreditReportId id;
    private final MemberId memberId;
    private final CreditReportTitle title;
    private final CreditGrade creditGrade;
    private final CreditScore creditScore;
    private final TotalDebtAmount totalDebtAmount;
    private final CreditCardLimitUsageRate creditCardLimitUsageRate;
    private final RecentDelinquencyCount recentDelinquencyCount;
    private final Issuer issuer;
    private final IssuedDate issuedDate;
    private final PersonalIdentifier personalIdentifier;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;

    public static CreditReport restore(
        CreditReportId id,
        MemberId memberId,
        CreditReportTitle title,
        CreditGrade creditGrade,
        CreditScore creditScore,
        TotalDebtAmount totalDebtAmount,
        CreditCardLimitUsageRate creditCardLimitUsageRate,
        RecentDelinquencyCount recentDelinquencyCount,
        Issuer issuer,
        IssuedDate issuedDate,
        PersonalIdentifier personalIdentifier,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
    ) {
        return new CreditReport(
            id,
            memberId,
            title,
            creditGrade,
            creditScore,
            totalDebtAmount,
            creditCardLimitUsageRate,
            recentDelinquencyCount,
            issuer,
            issuedDate,
            personalIdentifier,
            createdAt,
            updatedAt
        );
    }

    private CreditReport(
        CreditReportId id,
        MemberId memberId,
        CreditReportTitle title,
        CreditGrade creditGrade,
        CreditScore creditScore,
        TotalDebtAmount totalDebtAmount,
        CreditCardLimitUsageRate creditCardLimitUsageRate,
        RecentDelinquencyCount recentDelinquencyCount,
        Issuer issuer,
        IssuedDate issuedDate,
        PersonalIdentifier personalIdentifier,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
    ) {
        this.id = CreditAssert.requireNotNull(id, ExceptionType.CREDIT_REPORT_ID_REQUIRED);
        this.memberId = CreditAssert.requireNotNull(memberId, ExceptionType.CREDIT_REPORT_MEMBER_ID_REQUIRED);
        this.title = CreditAssert.requireNotNull(title, ExceptionType.CREDIT_REPORT_TITLE_REQUIRED);
        this.creditGrade = CreditAssert.requireNotNull(creditGrade, ExceptionType.CREDIT_GRADE_REQUIRED);
        this.creditScore = CreditAssert.requireNotNull(creditScore, ExceptionType.CREDIT_SCORE_REQUIRED);
        this.totalDebtAmount = CreditAssert.requireNotNull(totalDebtAmount, ExceptionType.TOTAL_DEBT_AMOUNT_REQUIRED);
        this.creditCardLimitUsageRate = CreditAssert.requireNotNull(
            creditCardLimitUsageRate,
            ExceptionType.CREDIT_CARD_LIMIT_USAGE_RATE_REQUIRED
        );
        this.recentDelinquencyCount = CreditAssert.requireNotNull(recentDelinquencyCount, ExceptionType.RECENT_DELINQUENCY_COUNT_REQUIRED);
        this.issuer = CreditAssert.requireNotNull(issuer, ExceptionType.ISSUER_REQUIRED);
        this.issuedDate = CreditAssert.requireNotNull(issuedDate, ExceptionType.ISSUED_DATE_REQUIRED);
        this.personalIdentifier = CreditAssert.requireNotNull(personalIdentifier, ExceptionType.PERSONAL_IDENTIFIER_REQUIRED);
        this.createdAt = CreditAssert.requireNotNull(createdAt, ExceptionType.CREDIT_REPORT_CREATED_AT_REQUIRED);
        this.updatedAt = CreditAssert.requireNotNull(updatedAt, ExceptionType.CREDIT_REPORT_UPDATED_AT_REQUIRED);
    }

    public boolean matchesKeyword(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return true;
        }

        String normalizedKeyword = keyword.trim().toLowerCase(Locale.ROOT);
        return title.contains(normalizedKeyword) || issuer.contains(normalizedKeyword);
    }

    public boolean hasGrade(CreditGrade grade) {
        if (grade == null) {
            return true;
        }

        return creditGrade.equals(grade);
    }

    public boolean isIssuedBetween(LocalDate from, LocalDate to) {
        return issuedDate.isBetween(from, to);
    }

    public MaskedPersonalIdentifier maskPersonalIdentifier() {
        return personalIdentifier.mask();
    }

    public CreditReportId id() {
        return id;
    }

    public MemberId memberId() {
        return memberId;
    }

    public CreditReportTitle title() {
        return title;
    }

    public CreditGrade creditGrade() {
        return creditGrade;
    }

    public CreditScore creditScore() {
        return creditScore;
    }

    public TotalDebtAmount totalDebtAmount() {
        return totalDebtAmount;
    }

    public CreditCardLimitUsageRate creditCardLimitUsageRate() {
        return creditCardLimitUsageRate;
    }

    public RecentDelinquencyCount recentDelinquencyCount() {
        return recentDelinquencyCount;
    }

    public Issuer issuer() {
        return issuer;
    }

    public IssuedDate issuedDate() {
        return issuedDate;
    }

    public PersonalIdentifier personalIdentifier() {
        return personalIdentifier;
    }

    public LocalDateTime createdAt() {
        return createdAt;
    }

    public LocalDateTime updatedAt() {
        return updatedAt;
    }
}
