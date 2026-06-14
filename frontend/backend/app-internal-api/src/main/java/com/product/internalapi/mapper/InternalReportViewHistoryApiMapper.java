package com.product.internalapi.mapper;

import com.product.command.RecordReportViewHistoryCommand;
import com.product.internalapi.dto.request.RecordReportViewHistoryRequest;
import com.product.internalapi.dto.request.ReportViewHistorySearchRequest;
import com.product.internalapi.dto.response.PageResponse;
import com.product.internalapi.dto.response.ReportViewHistoryResponse;
import com.product.query.ReportViewHistorySearchQuery;
import com.product.result.PageResult;
import com.product.result.ReportViewHistoryResult;
import java.util.ArrayList;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface InternalReportViewHistoryApiMapper {

    default RecordReportViewHistoryCommand toCommand(Long memberId, RecordReportViewHistoryRequest request) {
        return new RecordReportViewHistoryCommand(memberId, request.reportId());
    }

    @Mapping(target = "memberId", source = "memberId")
    @Mapping(target = "page", expression = "java(request.pageOrDefault())")
    @Mapping(target = "size", expression = "java(request.sizeOrDefault())")
    ReportViewHistorySearchQuery toQuery(Long memberId, ReportViewHistorySearchRequest request);

    ReportViewHistoryResponse toResponse(ReportViewHistoryResult result);

    default PageResponse<ReportViewHistoryResponse> toPageResponse(
        PageResult<ReportViewHistoryResult> result
    ) {
        List<ReportViewHistoryResponse> content = new ArrayList<>();

        for (ReportViewHistoryResult item : result.content()) {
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
