package com.product.port;

import com.product.credit.CreditReport;
import com.product.credit.CreditReportId;
import java.util.Optional;

public interface CreditReportRepositoryPort {

    PortPageResult<CreditReport> search(CreditReportSearchCondition condition);

    Optional<CreditReport> findById(CreditReportId reportId);
}
