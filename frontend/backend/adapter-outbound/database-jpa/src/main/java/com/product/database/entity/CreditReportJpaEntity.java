package com.product.database.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "credit_reports")
public class CreditReportJpaEntity {

    @Id
    @Column(length = 30)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "member_id", nullable = false)
    private MemberJpaEntity member;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(name = "credit_grade", nullable = false)
    private byte creditGrade;

    @Column(name = "credit_score", nullable = false)
    private int creditScore;

    @Column(name = "total_debt_amount", nullable = false)
    private long totalDebtAmount;

    @Column(name = "credit_card_limit_usage_rate", nullable = false, precision = 5, scale = 2)
    private BigDecimal creditCardLimitUsageRate;

    @Column(name = "recent_delinquency_count", nullable = false)
    private int recentDelinquencyCount;

    @Column(name = "issuer_name", nullable = false, length = 100)
    private String issuerName;

    @Column(name = "issued_at", nullable = false)
    private LocalDate issuedAt;

    @Column(name = "personal_identifier", nullable = false, length = 20)
    private String personalIdentifier;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    protected CreditReportJpaEntity() {
    }

    public String id() {
        return id;
    }

    public MemberJpaEntity member() {
        return member;
    }

    public String title() {
        return title;
    }

    public int creditGrade() {
        return creditGrade;
    }

    public int creditScore() {
        return creditScore;
    }

    public long totalDebtAmount() {
        return totalDebtAmount;
    }

    public BigDecimal creditCardLimitUsageRate() {
        return creditCardLimitUsageRate;
    }

    public int recentDelinquencyCount() {
        return recentDelinquencyCount;
    }

    public String issuerName() {
        return issuerName;
    }

    public LocalDate issuedAt() {
        return issuedAt;
    }

    public String personalIdentifier() {
        return personalIdentifier;
    }

    public LocalDateTime createdAt() {
        return createdAt;
    }

    public LocalDateTime updatedAt() {
        return updatedAt;
    }
}
