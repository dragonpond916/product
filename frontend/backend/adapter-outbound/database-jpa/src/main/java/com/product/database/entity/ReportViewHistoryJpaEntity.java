package com.product.database.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "report_view_histories")
public class ReportViewHistoryJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "member_id", nullable = false)
    private MemberJpaEntity member;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "report_id", nullable = false)
    private CreditReportJpaEntity report;

    @Column(name = "viewed_at", nullable = false)
    private LocalDateTime viewedAt;

    protected ReportViewHistoryJpaEntity() {
    }

    public ReportViewHistoryJpaEntity(
        Long id,
        MemberJpaEntity member,
        CreditReportJpaEntity report,
        LocalDateTime viewedAt
    ) {
        this.id = id;
        this.member = member;
        this.report = report;
        this.viewedAt = viewedAt;
    }

    public Long id() {
        return id;
    }

    public MemberJpaEntity member() {
        return member;
    }

    public CreditReportJpaEntity report() {
        return report;
    }

    public LocalDateTime viewedAt() {
        return viewedAt;
    }
}
