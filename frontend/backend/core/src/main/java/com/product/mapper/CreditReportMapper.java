package com.product.mapper;

import com.product.credit.CreditReport;
import com.product.dto.response.CreditReportDetailResponse;
import com.product.dto.response.CreditReportSummaryResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface CreditReportMapper {

    @Mapping(target = "reportId", expression = "java(report.id().value())")
    @Mapping(target = "title", expression = "java(report.title().value())")
    @Mapping(target = "creditGrade", expression = "java(report.creditGrade().value())")
    @Mapping(target = "creditScore", expression = "java(report.creditScore().value())")
    @Mapping(target = "issuerName", expression = "java(report.issuer().name())")
    @Mapping(target = "issuedAt", expression = "java(report.issuedDate().value())")
    CreditReportSummaryResponse toSummaryResponse(CreditReport report);

    @Mapping(target = "reportId", expression = "java(report.id().value())")
    @Mapping(target = "title", expression = "java(report.title().value())")
    @Mapping(target = "creditGrade", expression = "java(report.creditGrade().value())")
    @Mapping(target = "creditScore", expression = "java(report.creditScore().value())")
    @Mapping(target = "totalDebtAmount", expression = "java(report.totalDebtAmount().value())")
    @Mapping(target = "creditCardLimitUsageRate", expression = "java(report.creditCardLimitUsageRate().value())")
    @Mapping(target = "recentDelinquencyCount", expression = "java(report.recentDelinquencyCount().value())")
    @Mapping(target = "issuerName", expression = "java(report.issuer().name())")
    @Mapping(target = "issuedAt", expression = "java(report.issuedDate().value())")
    @Mapping(target = "maskedPersonalIdentifier", expression = "java(report.maskPersonalIdentifier().value())")
    CreditReportDetailResponse toDetailResponse(CreditReport report);
}
