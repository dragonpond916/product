package com.product.mapper;

import com.product.dto.response.ReportViewHistoryResponse;
import com.product.port.ReportViewHistoryRow;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface ReportViewHistoryMapper {

    @Mapping(target = "historyId", expression = "java(row.historyId())")
    @Mapping(target = "reportId", expression = "java(row.reportId())")
    @Mapping(target = "title", expression = "java(row.title())")
    @Mapping(target = "creditGrade", expression = "java(row.creditGrade())")
    @Mapping(target = "creditScore", expression = "java(row.creditScore())")
    @Mapping(target = "issuerName", expression = "java(row.issuerName())")
    @Mapping(target = "issuedAt", expression = "java(row.issuedAt())")
    @Mapping(target = "viewedAt", expression = "java(row.viewedAt())")
    ReportViewHistoryResponse toResponse(ReportViewHistoryRow row);
}
