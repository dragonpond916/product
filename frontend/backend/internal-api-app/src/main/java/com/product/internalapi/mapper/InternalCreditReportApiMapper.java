package com.product.internalapi.mapper;

import com.product.internalapi.dto.request.CreditReportSearchRequest;
import com.product.internalapi.dto.response.CreditReportDetailResponse;
import com.product.internalapi.dto.response.CreditReportSummaryResponse;
import com.product.internalapi.dto.response.PageResponse;
import com.product.query.CreditReportDetailQuery;
import com.product.query.CreditReportSearchQuery;
import com.product.result.CreditReportDetailResult;
import com.product.result.CreditReportSummaryResult;
import com.product.result.PageResult;
import java.util.ArrayList;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface InternalCreditReportApiMapper {

    default CreditReportSearchQuery toQuery(Long memberId, CreditReportSearchRequest request) {
        return new CreditReportSearchQuery(
            memberId,
            request.keyword(),
            request.grade(),
            request.issuedFrom(),
            request.issuedTo(),
            request.sort(),
            request.pageOrDefault(),
            request.sizeOrDefault()
        );
    }

    default CreditReportDetailQuery toDetailQuery(Long memberId, String reportId) {
        return new CreditReportDetailQuery(memberId, reportId);
    }

    CreditReportSummaryResponse toResponse(CreditReportSummaryResult result);

    CreditReportDetailResponse toResponse(CreditReportDetailResult result);

    default PageResponse<CreditReportSummaryResponse> toSummaryPageResponse(
        PageResult<CreditReportSummaryResult> result
    ) {
        List<CreditReportSummaryResponse> content = new ArrayList<>();

        for (CreditReportSummaryResult item : result.content()) {
            content.add(toResponse(item));
        }

        return new PageResponse<>(
            content,
            result.page(),
            result.size(),
            result.totalElements(),
            result.totalPages(),
            result.hasNext()
        );
    }
}
