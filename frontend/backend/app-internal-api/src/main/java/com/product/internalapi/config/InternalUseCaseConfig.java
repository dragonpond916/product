package com.product.internalapi.config;

import com.product.mapper.AuthMapper;
import com.product.mapper.CreditReportMapper;
import com.product.mapper.MemberMapper;
import com.product.mapper.ReportViewHistoryMapper;
import com.product.port.CreditReportRepositoryPort;
import com.product.port.MemberRepositoryPort;
import com.product.port.PasswordEncoderPort;
import com.product.port.RefreshTokenGeneratorPort;
import com.product.port.RefreshTokenHasherPort;
import com.product.port.RefreshTokenRepositoryPort;
import com.product.port.ReportViewHistoryRepositoryPort;
import com.product.port.TokenIssuerPort;
import com.product.service.LoginService;
import com.product.service.LoginUseCase;
import com.product.service.LogoutService;
import com.product.service.LogoutUseCase;
import com.product.service.ReissueTokenService;
import com.product.service.ReissueTokenUseCase;
import com.product.service.GetCreditReportDetailService;
import com.product.service.GetCreditReportDetailUseCase;
import com.product.service.RecordReportViewHistoryService;
import com.product.service.RecordReportViewHistoryUseCase;
import com.product.service.SearchCreditReportsService;
import com.product.service.SearchCreditReportsUseCase;
import com.product.service.SearchMyReportViewHistoriesService;
import com.product.service.SearchMyReportViewHistoriesUseCase;
import com.product.service.SignUpService;
import com.product.service.SignUpUseCase;
import com.product.service.TokenBundleService;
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
    public AuthMapper authMapper() {
        return Mappers.getMapper(AuthMapper.class);
    }

    @Bean
    public MemberMapper memberMapper() {
        return Mappers.getMapper(MemberMapper.class);
    }

    @Bean
    public TokenBundleService tokenBundleService(
        TokenIssuerPort tokenIssuerPort,
        RefreshTokenGeneratorPort refreshTokenGeneratorPort,
        RefreshTokenHasherPort refreshTokenHasherPort,
        RefreshTokenRepositoryPort refreshTokenRepositoryPort,
        AuthMapper authMapper,
        JwtProperties jwtProperties
    ) {
        return new TokenBundleService(
            tokenIssuerPort,
            refreshTokenGeneratorPort,
            refreshTokenHasherPort,
            refreshTokenRepositoryPort,
            authMapper,
            jwtProperties.getRefreshTokenTtl()
        );
    }

    @Bean
    public SignUpUseCase signUpUseCase(
        MemberRepositoryPort memberRepositoryPort,
        PasswordEncoderPort passwordEncoderPort,
        MemberMapper memberMapper,
        Clock clock
    ) {
        return new SignUpService(
            memberRepositoryPort,
            passwordEncoderPort,
            memberMapper,
            clock
        );
    }

    @Bean
    public LoginUseCase loginUseCase(
        MemberRepositoryPort memberRepositoryPort,
        PasswordEncoderPort passwordEncoderPort,
        TokenBundleService tokenBundleService,
        Clock clock
    ) {
        return new LoginService(
            memberRepositoryPort,
            passwordEncoderPort,
            tokenBundleService,
            clock
        );
    }

    @Bean
    public ReissueTokenUseCase reissueTokenUseCase(
        RefreshTokenRepositoryPort refreshTokenRepositoryPort,
        RefreshTokenHasherPort refreshTokenHasherPort,
        MemberRepositoryPort memberRepositoryPort,
        TokenBundleService tokenBundleService,
        Clock clock
    ) {
        return new ReissueTokenService(
            refreshTokenRepositoryPort,
            refreshTokenHasherPort,
            memberRepositoryPort,
            tokenBundleService,
            clock
        );
    }

    @Bean
    public LogoutUseCase logoutUseCase(
        RefreshTokenRepositoryPort refreshTokenRepositoryPort,
        RefreshTokenHasherPort refreshTokenHasherPort,
        Clock clock
    ) {
        return new LogoutService(
            refreshTokenRepositoryPort,
            refreshTokenHasherPort,
            clock
        );
    }

    @Bean
    public SearchCreditReportsUseCase searchCreditReportsUseCase(
        MemberRepositoryPort memberRepositoryPort,
        CreditReportRepositoryPort creditReportRepositoryPort,
        CreditReportMapper creditReportMapper
    ) {
        return new SearchCreditReportsService(
            memberRepositoryPort,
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
