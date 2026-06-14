package com.product.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.product.credit.CreditCardLimitUsageRate;
import com.product.credit.CreditGrade;
import com.product.credit.CreditReport;
import com.product.credit.CreditReportId;
import com.product.credit.CreditReportTitle;
import com.product.credit.CreditScore;
import com.product.credit.IssuedDate;
import com.product.credit.Issuer;
import com.product.credit.PersonalIdentifier;
import com.product.credit.RecentDelinquencyCount;
import com.product.credit.TotalDebtAmount;
import com.product.query.CreditReportDetailQuery;
import com.product.query.CreditReportSearchQuery;
import com.product.result.CreditReportDetailResult;
import com.product.result.CreditReportSummaryResult;
import com.product.result.PageResult;
import com.product.history.ReportViewHistory;
import com.product.mapper.CreditReportMapper;
import com.product.member.Email;
import com.product.member.Member;
import com.product.member.MemberId;
import com.product.member.MemberRole;
import com.product.member.PasswordHash;
import com.product.port.CreditReportRepositoryPort;
import com.product.port.CreditReportSearchCondition;
import com.product.port.MemberRepositoryPort;
import com.product.port.PortPageResult;
import com.product.port.ReportViewHistoryRepositoryPort;
import com.product.type.ReportSortType;
import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CreditReportServiceTest {

    private static final Clock FIXED_CLOCK = Clock.fixed(
        Instant.parse("2026-06-12T01:00:00Z"),
        ZoneOffset.UTC
    );

    @Mock
    private MemberRepositoryPort memberRepositoryPort;

    @Mock
    private CreditReportRepositoryPort creditReportRepositoryPort;

    @Mock
    private ReportViewHistoryRepositoryPort reportViewHistoryRepositoryPort;

    private final CreditReportMapper creditReportMapper = Mappers.getMapper(CreditReportMapper.class);

    @Test
    void searchReturnsReportSummaryResultPage() {
        SearchCreditReportsService service = new SearchCreditReportsService(
            memberRepositoryPort,
            creditReportRepositoryPort,
            creditReportMapper
        );
        CreditReport report = createReport();
        ArgumentCaptor<CreditReportSearchCondition> conditionCaptor =
            ArgumentCaptor.forClass(CreditReportSearchCondition.class);

        when(memberRepositoryPort.findById(new MemberId(1L))).thenReturn(Optional.of(createMember()));
        when(creditReportRepositoryPort.search(any(CreditReportSearchCondition.class))).thenReturn(
            new PortPageResult<>(List.of(report), 1, 10, 1)
        );

        PageResult<CreditReportSummaryResult> response = service.search(
            new CreditReportSearchQuery(
                1L,
                "product",
                3,
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 12, 31),
                ReportSortType.CREDIT_SCORE_DESC,
                0,
                0
            )
        );

        verify(creditReportRepositoryPort).search(conditionCaptor.capture());
        assertThat(conditionCaptor.getValue().page()).isEqualTo(1);
        assertThat(conditionCaptor.getValue().size()).isEqualTo(10);
        assertThat(response.content()).hasSize(1);
        assertThat(response.content().getFirst().reportId()).isEqualTo("CR-00001");
    }

    @Test
    void getDetailReturnsMaskedDetailResultAndRecordsHistory() {
        LocalDateTime now = LocalDateTime.ofInstant(FIXED_CLOCK.instant(), FIXED_CLOCK.getZone());
        Member member = createMember();
        CreditReport report = createReport();
        GetCreditReportDetailService service = new GetCreditReportDetailService(
            memberRepositoryPort,
            creditReportRepositoryPort,
            reportViewHistoryRepositoryPort,
            creditReportMapper,
            FIXED_CLOCK
        );

        when(memberRepositoryPort.findById(new MemberId(1L))).thenReturn(Optional.of(member));
        when(creditReportRepositoryPort.findByIdAndMemberId(new CreditReportId("CR-00001"), new MemberId(1L))).thenReturn(Optional.of(report));

        CreditReportDetailResult response = service.getDetail(
            new CreditReportDetailQuery(1L, "CR-00001")
        );

        assertThat(response.reportId()).isEqualTo("CR-00001");
        assertThat(response.maskedPersonalIdentifier()).isEqualTo("900101-1******");
        verify(reportViewHistoryRepositoryPort).save(any(ReportViewHistory.class));
    }

    private CreditReport createReport() {
        LocalDateTime now = LocalDateTime.of(2026, 6, 12, 10, 0);

        return CreditReport.restore(
            new CreditReportId("CR-00001"),
            new MemberId(1L),
            new CreditReportTitle("Product Credit Report"),
            new CreditGrade(3),
            new CreditScore(820),
            new TotalDebtAmount(12_000_000L),
            new CreditCardLimitUsageRate(BigDecimal.valueOf(48.50)),
            new RecentDelinquencyCount(0),
            new Issuer("Product Credit Agency"),
            new IssuedDate(LocalDate.of(2026, 6, 1)),
            new PersonalIdentifier("900101-1000001"),
            now,
            now
        );
    }

    private Member createMember() {
        LocalDateTime now = LocalDateTime.ofInstant(FIXED_CLOCK.instant(), FIXED_CLOCK.getZone());

        return Member.restore(
            new MemberId(1L),
            new Email("user@product.test"),
            new PasswordHash("{bcrypt}hash"),
            MemberRole.USER,
            now,
            now
        );
    }
}
