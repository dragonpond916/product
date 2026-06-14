package com.product.internalapi.config;

import com.product.mapper.CreditReportMapper;
import com.product.mapper.ReportViewHistoryMapper;
import com.product.port.CreditReportRepositoryPort;
import com.product.port.MemberRepositoryPort;
import com.product.port.ReportViewHistoryRepositoryPort;
import com.product.service.GetCreditReportDetailService;
import com.product.service.GetCreditReportDetailUseCase;
import com.product.service.RecordReportViewHistoryService;
import com.product.service.RecordReportViewHistoryUseCase;
import com.product.service.SearchCreditReportsService;
import com.product.service.SearchCreditReportsUseCase;
import com.product.service.SearchMyReportViewHistoriesService;
import com.product.service.SearchMyReportViewHistoriesUseCase;
import java.time.Clock;
import org.mapstruct.factory.Mappers;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class InternalUseCaseConfig {

    @Bean
    public Clock clock() {
        return Clock.systemDefaultZone();
    }

    @Bean
    public CreditReportMapper creditReportMapper() {
        return Mappers.getMapper(CreditReportMapper.class);
    }

    @Bean
    public ReportViewHistoryMapper reportViewHistoryMapper() {
        return Mappers.getMapper(ReportViewHistoryMapper.class);
    }

    @Bean
    public SearchCreditReportsUseCase searchCreditReportsUseCase(
        CreditReportRepositoryPort creditReportRepositoryPort,
        CreditReportMapper creditReportMapper
    ) {
        return new SearchCreditReportsService(
            creditReportRepositoryPort,
            creditReportMapper
        );
    }

    @Bean
    public GetCreditReportDetailUseCase getCreditReportDetailUseCase(
        MemberRepositoryPort memberRepositoryPort,
        CreditReportRepositoryPort creditReportRepositoryPort,
        ReportViewHistoryRepositoryPort reportViewHistoryRepositoryPort,
        CreditReportMapper creditReportMapper,
        Clock clock
    ) {
        return new GetCreditReportDetailService(
            memberRepositoryPort,
            creditReportRepositoryPort,
            reportViewHistoryRepositoryPort,
            creditReportMapper,
            clock
        );
    }

    @Bean
    public RecordReportViewHistoryUseCase recordReportViewHistoryUseCase(
        MemberRepositoryPort memberRepositoryPort,
        CreditReportRepositoryPort creditReportRepositoryPort,
        ReportViewHistoryRepositoryPort reportViewHistoryRepositoryPort,
        ReportViewHistoryMapper reportViewHistoryMapper,
        Clock clock
    ) {
        return new RecordReportViewHistoryService(
            memberRepositoryPort,
            creditReportRepositoryPort,
            reportViewHistoryRepositoryPort,
            reportViewHistoryMapper,
            clock
        );
    }

    @Bean
    public SearchMyReportViewHistoriesUseCase searchMyReportViewHistoriesUseCase(
        MemberRepositoryPort memberRepositoryPort,
        ReportViewHistoryRepositoryPort reportViewHistoryRepositoryPort,
        ReportViewHistoryMapper reportViewHistoryMapper
    ) {
        return new SearchMyReportViewHistoriesService(
            memberRepositoryPort,
            reportViewHistoryRepositoryPort,
            reportViewHistoryMapper
        );
    }
}
