package com.product.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.product.dto.request.SignUpRequest;
import com.product.dto.response.MemberResponse;
import com.product.exception.CoreException;
import com.product.mapper.MemberMapper;
import com.product.member.Email;
import com.product.member.Member;
import com.product.member.MemberId;
import com.product.member.MemberRole;
import com.product.member.Password;
import com.product.member.PasswordHash;
import com.product.port.MemberRepositoryPort;
import com.product.port.PasswordEncoderPort;
import com.product.type.CoreErrorType;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class SignUpServiceTest {

    private static final Clock FIXED_CLOCK = Clock.fixed(
        Instant.parse("2026-06-12T01:00:00Z"),
        ZoneOffset.UTC
    );

    @Mock
    private MemberRepositoryPort memberRepositoryPort;

    @Mock
    private PasswordEncoderPort passwordEncoderPort;

    private final MemberMapper memberMapper = Mappers.getMapper(MemberMapper.class);

    @Test
    void signUpReturnsMemberResponseDto() {
        SignUpService signUpService = new SignUpService(
            memberRepositoryPort,
            passwordEncoderPort,
            memberMapper,
            FIXED_CLOCK
        );
        Email email = new Email("user@product.test");
        Password password = new Password("Password1!");
        PasswordHash passwordHash = new PasswordHash("{bcrypt}hash");
        LocalDateTime now = LocalDateTime.ofInstant(FIXED_CLOCK.instant(), FIXED_CLOCK.getZone());

        when(memberRepositoryPort.existsByEmail(email)).thenReturn(false);
        when(passwordEncoderPort.encode(password)).thenReturn(passwordHash);
        when(memberRepositoryPort.save(any(Member.class))).thenReturn(
            Member.restore(new MemberId(1L), email, passwordHash, MemberRole.USER, now, now)
        );

        MemberResponse response = signUpService.signUp(
            new SignUpRequest("USER@PRODUCT.TEST", "Password1!")
        );

        assertThat(response.memberId()).isEqualTo(1L);
        assertThat(response.email()).isEqualTo("user@product.test");
        assertThat(response.role()).isEqualTo("USER");
        verify(memberRepositoryPort).save(any(Member.class));
    }

    @Test
    void duplicatedEmailIsRejected() {
        SignUpService signUpService = new SignUpService(
            memberRepositoryPort,
            passwordEncoderPort,
            memberMapper,
            FIXED_CLOCK
        );
        Email email = new Email("user@product.test");

        when(memberRepositoryPort.existsByEmail(email)).thenReturn(true);

        assertThatThrownBy(() -> signUpService.signUp(new SignUpRequest("user@product.test", "Password1!")))
            .isInstanceOfSatisfying(CoreException.class, exception ->
                assertThat(exception.errorType()).isEqualTo(CoreErrorType.DUPLICATED_EMAIL)
            );
    }
}
