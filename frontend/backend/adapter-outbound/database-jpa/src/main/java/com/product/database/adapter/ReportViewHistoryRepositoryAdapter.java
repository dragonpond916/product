package com.product.database.adapter;

import com.product.database.entity.CreditReportJpaEntity;
import com.product.database.entity.MemberJpaEntity;
import com.product.database.entity.QCreditReportJpaEntity;
import com.product.database.entity.QReportViewHistoryJpaEntity;
import com.product.database.mapper.ReportViewHistoryJpaMapper;
import com.product.database.repository.CreditReportJpaRepository;
import com.product.database.repository.MemberJpaRepository;
import com.product.database.repository.ReportViewHistoryJpaRepository;
import com.product.history.ReportViewHistory;
import com.product.member.MemberId;
import com.product.port.PortPageResult;
import com.product.port.ReportViewHistoryRepositoryPort;
import com.product.port.ReportViewHistoryRow;
import com.querydsl.core.Tuple;
import com.querydsl.jpa.impl.JPAQueryFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class ReportViewHistoryRepositoryAdapter implements ReportViewHistoryRepositoryPort {

    private static final QReportViewHistoryJpaEntity history = QReportViewHistoryJpaEntity.reportViewHistoryJpaEntity;
    private static final QCreditReportJpaEntity report = QCreditReportJpaEntity.creditReportJpaEntity;

    private final ReportViewHistoryJpaRepository reportViewHistoryJpaRepository;
    private final MemberJpaRepository memberJpaRepository;
    private final CreditReportJpaRepository creditReportJpaRepository;
    private final ReportViewHistoryJpaMapper reportViewHistoryJpaMapper;
    private final JPAQueryFactory queryFactory;

    public ReportViewHistoryRepositoryAdapter(
        ReportViewHistoryJpaRepository reportViewHistoryJpaRepository,
        MemberJpaRepository memberJpaRepository,
        CreditReportJpaRepository creditReportJpaRepository,
        ReportViewHistoryJpaMapper reportViewHistoryJpaMapper,
        JPAQueryFactory queryFactory
    ) {
        this.reportViewHistoryJpaRepository = Objects.requireNonNull(reportViewHistoryJpaRepository, "reportViewHistoryJpaRepository must not be null");
        this.memberJpaRepository = Objects.requireNonNull(memberJpaRepository, "memberJpaRepository must not be null");
        this.creditReportJpaRepository = Objects.requireNonNull(creditReportJpaRepository, "creditReportJpaRepository must not be null");
        this.reportViewHistoryJpaMapper = Objects.requireNonNull(reportViewHistoryJpaMapper, "reportViewHistoryJpaMapper must not be null");
        this.queryFactory = Objects.requireNonNull(queryFactory, "queryFactory must not be null");
    }

    @Override
    @Transactional
    public ReportViewHistory save(ReportViewHistory history) {
        MemberJpaEntity member = memberJpaRepository.getReferenceById(history.memberId().value());
        CreditReportJpaEntity report = creditReportJpaRepository.getReferenceById(history.reportId().value());

        return reportViewHistoryJpaMapper.toDomain(
            reportViewHistoryJpaRepository.save(reportViewHistoryJpaMapper.toEntity(history, member, report))
        );
    }

    @Override
    @Transactional(readOnly = true)
    public PortPageResult<ReportViewHistoryRow> searchByMemberId(MemberId memberId, int page, int size) {
        List<Tuple> tuples = queryFactory
            .select(
                history.id,
                report.id,
                report.title,
                report.creditGrade,
                report.creditScore,
                report.issuerName,
                report.issuedAt,
                history.viewedAt
            )
            .from(history)
            .join(history.report, report)
            .where(history.member.id.eq(memberId.value()), report.member.id.eq(memberId.value()))
            .orderBy(history.viewedAt.desc(), history.id.desc())
            .offset(offsetOf(page, size))
            .limit(size)
            .fetch();
        Long totalElements = queryFactory
            .select(history.id.count())
            .from(history)
            .join(history.report, report)
            .where(history.member.id.eq(memberId.value()), report.member.id.eq(memberId.value()))
            .fetchOne();

        return new PortPageResult<>(
            toRows(tuples),
            page,
            size,
            totalElements == null ? 0 : totalElements
        );
    }

    private long offsetOf(int page, int size) {
        return (long) (page - 1) * size;
    }

    private List<ReportViewHistoryRow> toRows(List<Tuple> tuples) {
        List<ReportViewHistoryRow> rows = new ArrayList<>();

        for (Tuple tuple : tuples) {
            Byte creditGrade = tuple.get(report.creditGrade);

            rows.add(new ReportViewHistoryRow(
                tuple.get(history.id),
                tuple.get(report.id),
                tuple.get(report.title),
                creditGrade == null ? 0 : creditGrade,
                tuple.get(report.creditScore),
                tuple.get(report.issuerName),
                tuple.get(report.issuedAt),
                tuple.get(history.viewedAt)
            ));
        }

        return rows;
    }
}
