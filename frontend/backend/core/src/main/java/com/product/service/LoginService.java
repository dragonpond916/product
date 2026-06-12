package com.product.service;

import com.product.dto.request.LoginRequest;
import com.product.dto.response.AuthTokensResponse;
import com.product.exception.CoreException;
import com.product.member.Email;
import com.product.member.Member;
import com.product.member.Password;
import com.product.port.MemberRepositoryPort;
import com.product.port.PasswordEncoderPort;
import com.product.type.CoreErrorType;
import java.time.Clock;
import java.time.LocalDateTime;
import java.util.Objects;

public class LoginService implements LoginUseCase {

    private final MemberRepositoryPort memberRepositoryPort;
    private final PasswordEncoderPort passwordEncoderPort;
    private final TokenBundleService tokenBundleService;
    private final Clock clock;

    public LoginService(
        MemberRepositoryPort memberRepositoryPort,
        PasswordEncoderPort passwordEncoderPort,
        TokenBundleService tokenBundleService,
        Clock clock
    ) {
        this.memberRepositoryPort = Objects.requireNonNull(memberRepositoryPort, "memberRepositoryPort must not be null");
        this.passwordEncoderPort = Objects.requireNonNull(passwordEncoderPort, "passwordEncoderPort must not be null");
        this.tokenBundleService = Objects.requireNonNull(tokenBundleService, "tokenBundleService must not be null");
        this.clock = Objects.requireNonNull(clock, "clock must not be null");
    }

    @Override
    public AuthTokensResponse login(LoginRequest request) {
        Email email = new Email(request.email());
        Password password = new Password(request.password());
        Member member = memberRepositoryPort.findByEmail(email)
            .orElseThrow(() -> new CoreException(CoreErrorType.MEMBER_NOT_FOUND));

        if (!passwordEncoderPort.matches(password, member.passwordHash())) {
            throw new CoreException(CoreErrorType.PASSWORD_MISMATCH);
        }

        return tokenBundleService.issue(member, LocalDateTime.now(clock));
    }
}
