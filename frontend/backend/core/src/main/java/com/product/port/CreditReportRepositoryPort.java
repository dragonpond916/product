package com.product.port;

import com.product.credit.CreditReport;
import com.product.credit.CreditReportId;
import com.product.member.MemberId;
import java.util.Optional;

public interface CreditReportRepositoryPort {

    PortPageResult<CreditReport> search(CreditReportSearchCondition condition);

    Optional<CreditReport> findByIdAndMemberId(CreditReportId reportId, MemberId memberId);
}
