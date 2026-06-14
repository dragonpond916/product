package com.product.port;

import com.product.credit.CreditGrade;
import com.product.member.MemberId;
import com.product.type.ReportSortType;
import java.time.LocalDate;
import java.util.Objects;

public record CreditReportSearchCondition(
    MemberId memberId,
    String keyword,
    CreditGrade grade,
    LocalDate issuedFrom,
    LocalDate issuedTo,
    ReportSortType sort,
    int page,
    int size
) {
    public CreditReportSearchCondition {
        Objects.requireNonNull(memberId, "회원 ID는 필수입니다.");
    }
}
