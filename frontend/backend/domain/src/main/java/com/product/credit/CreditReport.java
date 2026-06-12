package com.product.credit;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Locale;
import java.util.Objects;

public class CreditReport {

    private final CreditReportId id;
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
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.title = Objects.requireNonNull(title, "title must not be null");
        this.creditGrade = Objects.requireNonNull(creditGrade, "creditGrade must not be null");
        this.creditScore = Objects.requireNonNull(creditScore, "creditScore must not be null");
        this.totalDebtAmount = Objects.requireNonNull(totalDebtAmount, "totalDebtAmount must not be null");
        this.creditCardLimitUsageRate = Objects.requireNonNull(creditCardLimitUsageRate, "creditCardLimitUsageRate must not be null");
        this.recentDelinquencyCount = Objects.requireNonNull(recentDelinquencyCount, "recentDelinquencyCount must not be null");
        this.issuer = Objects.requireNonNull(issuer, "issuer must not be null");
        this.issuedDate = Objects.requireNonNull(issuedDate, "issuedDate must not be null");
        this.personalIdentifier = Objects.requireNonNull(personalIdentifier, "personalIdentifier must not be null");
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt must not be null");
        this.updatedAt = Objects.requireNonNull(updatedAt, "updatedAt must not be null");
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
