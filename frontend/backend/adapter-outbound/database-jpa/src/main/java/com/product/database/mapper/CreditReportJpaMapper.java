package com.product.database.mapper;

import com.product.credit.CreditCardLimitUsageRate;
import com.product.credit.CreditGrade;
import com.product.credit.CreditReport;
import com.product.credit.CreditReportId;
import com.product.credit.CreditReportTitle;
import com.product.credit.CreditScore;
import com.product.credit.IssuedDate;
import com.product.credit.Issuer;
import com.product.credit.PersonalIdentifier;
import com.product.credit.RecentDelinquencyCount;
import com.product.credit.TotalDebtAmount;
import com.product.database.entity.CreditReportJpaEntity;
import com.product.member.MemberId;
import org.springframework.stereotype.Component;

@Component
public class CreditReportJpaMapper {

    public CreditReport toDomain(CreditReportJpaEntity entity) {
        return CreditReport.restore(
            new CreditReportId(entity.id()),
            new MemberId(entity.member().id()),
            new CreditReportTitle(entity.title()),
            new CreditGrade(entity.creditGrade()),
            new CreditScore(entity.creditScore()),
            new TotalDebtAmount(entity.totalDebtAmount()),
            new CreditCardLimitUsageRate(entity.creditCardLimitUsageRate()),
            new RecentDelinquencyCount(entity.recentDelinquencyCount()),
            new Issuer(entity.issuerName()),
            new IssuedDate(entity.issuedAt()),
            new PersonalIdentifier(entity.personalIdentifier()),
            entity.createdAt(),
            entity.updatedAt()
        );
    }
}
