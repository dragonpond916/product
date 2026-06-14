package com.product.credit;

import com.product.member.MemberId;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Locale;
import java.util.Objects;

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
        this.id = Objects.requireNonNull(id, "리포트 ID는 필수입니다.");
        this.memberId = Objects.requireNonNull(memberId, "회원 ID는 필수입니다.");
        this.title = Objects.requireNonNull(title, "리포트 제목은 필수입니다.");
        this.creditGrade = Objects.requireNonNull(creditGrade, "신용등급은 필수입니다.");
        this.creditScore = Objects.requireNonNull(creditScore, "신용점수는 필수입니다.");
        this.totalDebtAmount = Objects.requireNonNull(totalDebtAmount, "총 부채 금액은 필수입니다.");
        this.creditCardLimitUsageRate = Objects.requireNonNull(creditCardLimitUsageRate, "카드 한도 사용률은 필수입니다.");
        this.recentDelinquencyCount = Objects.requireNonNull(recentDelinquencyCount, "최근 연체 건수는 필수입니다.");
        this.issuer = Objects.requireNonNull(issuer, "발급기관은 필수입니다.");
        this.issuedDate = Objects.requireNonNull(issuedDate, "발급일자는 필수입니다.");
        this.personalIdentifier = Objects.requireNonNull(personalIdentifier, "개인 식별정보는 필수입니다.");
        this.createdAt = Objects.requireNonNull(createdAt, "리포트 생성일시는 필수입니다.");
        this.updatedAt = Objects.requireNonNull(updatedAt, "리포트 수정일시는 필수입니다.");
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
