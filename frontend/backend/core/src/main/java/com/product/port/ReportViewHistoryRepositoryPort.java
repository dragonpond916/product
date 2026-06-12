package com.product.port;

import com.product.history.ReportViewHistory;
import com.product.member.MemberId;

public interface ReportViewHistoryRepositoryPort {

    ReportViewHistory save(ReportViewHistory history);

    PageResult<ReportViewHistoryRow> searchByMemberId(MemberId memberId, int page, int size);
}
