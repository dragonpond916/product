package com.product.database.adapter;

import com.product.credit.CreditReport;
import com.product.credit.CreditReportId;
import com.product.database.entity.CreditReportJpaEntity;
import com.product.database.entity.QCreditReportJpaEntity;
import com.product.database.mapper.CreditReportJpaMapper;
import com.product.database.repository.CreditReportJpaRepository;
import com.product.member.MemberId;
import com.product.port.CreditReportRepositoryPort;
import com.product.port.CreditReportSearchCondition;
import com.product.port.PortPageResult;
import com.product.type.ReportSortType;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.jpa.impl.JPAQueryFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class CreditReportRepositoryAdapter implements CreditReportRepositoryPort {

    private static final QCreditReportJpaEntity creditReport = QCreditReportJpaEntity.creditReportJpaEntity;

    private final CreditReportJpaRepository creditReportJpaRepository;
    private final CreditReportJpaMapper creditReportJpaMapper;
    private final JPAQueryFactory queryFactory;

    public CreditReportRepositoryAdapter(
        CreditReportJpaRepository creditReportJpaRepository,
        CreditReportJpaMapper creditReportJpaMapper,
        JPAQueryFactory queryFactory
    ) {
        this.creditReportJpaRepository = Objects.requireNonNull(creditReportJpaRepository, "creditReportJpaRepository must not be null");
        this.creditReportJpaMapper = Objects.requireNonNull(creditReportJpaMapper, "creditReportJpaMapper must not be null");
        this.queryFactory = Objects.requireNonNull(queryFactory, "queryFactory must not be null");
    }

    @Override
    @Transactional(readOnly = true)
    public PortPageResult<CreditReport> search(CreditReportSearchCondition condition) {
        BooleanBuilder where = buildSearchCondition(condition);
        List<CreditReportJpaEntity> entities = queryFactory
            .selectFrom(creditReport)
            .where(where)
            .orderBy(orderOf(condition.sort()))
            .offset(offsetOf(condition.page(), condition.size()))
            .limit(condition.size())
            .fetch();
        Long totalElements = queryFactory
            .select(creditReport.id.count())
            .from(creditReport)
            .where(where)
            .fetchOne();

        return new PortPageResult<>(
            toDomains(entities),
            condition.page(),
            condition.size(),
            totalElements == null ? 0 : totalElements
        );
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CreditReport> findByIdAndMemberId(CreditReportId reportId, MemberId memberId) {
        return creditReportJpaRepository.findByIdAndMember_Id(reportId.value(), memberId.value())
            .map(creditReportJpaMapper::toDomain);
    }

    private BooleanBuilder buildSearchCondition(CreditReportSearchCondition condition) {
        BooleanBuilder builder = new BooleanBuilder();
        builder.and(creditReport.member.id.eq(condition.memberId().value()));

        if (condition.keyword() != null && !condition.keyword().isBlank()) {
            String keyword = condition.keyword().trim().toLowerCase(Locale.ROOT);
            builder.and(
                creditReport.title.lower().contains(keyword)
                    .or(creditReport.issuerName.lower().contains(keyword))
            );
        }

        if (condition.grade() != null) {
            builder.and(creditReport.creditGrade.eq((byte) condition.grade().value()));
        }

        if (condition.issuedFrom() != null) {
            builder.and(creditReport.issuedAt.goe(condition.issuedFrom()));
        }

        if (condition.issuedTo() != null) {
            builder.and(creditReport.issuedAt.loe(condition.issuedTo()));
        }

        return builder;
    }

    private OrderSpecifier<?> orderOf(ReportSortType sortType) {
        ReportSortType sort = sortType == null ? ReportSortType.defaultSort() : sortType;

        return switch (sort) {
            case ISSUED_AT_ASC -> creditReport.issuedAt.asc();
            case ISSUED_AT_DESC -> creditReport.issuedAt.desc();
            case CREDIT_SCORE_ASC -> creditReport.creditScore.asc();
            case CREDIT_SCORE_DESC -> creditReport.creditScore.desc();
        };
    }

    private long offsetOf(int page, int size) {
        return (long) (page - 1) * size;
    }

    private List<CreditReport> toDomains(List<CreditReportJpaEntity> entities) {
        List<CreditReport> reports = new ArrayList<>();

        for (CreditReportJpaEntity entity : entities) {
            reports.add(creditReportJpaMapper.toDomain(entity));
        }

        return reports;
    }
}
