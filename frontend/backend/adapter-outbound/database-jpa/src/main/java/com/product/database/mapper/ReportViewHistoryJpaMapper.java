package com.product.database.mapper;

import com.product.credit.CreditReportId;
import com.product.database.entity.CreditReportJpaEntity;
import com.product.database.entity.MemberJpaEntity;
import com.product.database.entity.ReportViewHistoryJpaEntity;
import com.product.history.ReportViewHistory;
import com.product.history.ReportViewHistoryId;
import com.product.member.MemberId;
import org.springframework.stereotype.Component;

@Component
public class ReportViewHistoryJpaMapper {

    public ReportViewHistory toDomain(ReportViewHistoryJpaEntity entity) {
        return ReportViewHistory.restore(
            new ReportViewHistoryId(entity.id()),
            new MemberId(entity.member().id()),
            new CreditReportId(entity.report().id()),
            entity.viewedAt()
        );
    }

    public ReportViewHistoryJpaEntity toEntity(
        ReportViewHistory history,
        MemberJpaEntity member,
        CreditReportJpaEntity report
    ) {
        Long id = history.id() == null ? null : history.id().value();

        return new ReportViewHistoryJpaEntity(
            id,
            member,
            report,
            history.viewedAt()
        );
    }
}
