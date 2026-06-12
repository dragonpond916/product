package com.product.service;

import com.product.dto.request.SignUpRequest;
import com.product.dto.response.MemberResponse;
import com.product.exception.CoreException;
import com.product.mapper.MemberMapper;
import com.product.member.Email;
import com.product.member.Member;
import com.product.member.Password;
import com.product.member.PasswordHash;
import com.product.port.MemberRepositoryPort;
import com.product.port.PasswordEncoderPort;
import com.product.type.CoreErrorType;
import java.time.Clock;
import java.time.LocalDateTime;
import java.util.Objects;

public class SignUpService implements SignUpUseCase {

    private final MemberRepositoryPort memberRepositoryPort;
    private final PasswordEncoderPort passwordEncoderPort;
    private final MemberMapper memberMapper;
    private final Clock clock;

    public SignUpService(
        MemberRepositoryPort memberRepositoryPort,
        PasswordEncoderPort passwordEncoderPort,
        MemberMapper memberMapper,
        Clock clock
    ) {
        this.memberRepositoryPort = Objects.requireNonNull(memberRepositoryPort, "memberRepositoryPort must not be null");
        this.passwordEncoderPort = Objects.requireNonNull(passwordEncoderPort, "passwordEncoderPort must not be null");
        this.memberMapper = Objects.requireNonNull(memberMapper, "memberMapper must not be null");
        this.clock = Objects.requireNonNull(clock, "clock must not be null");
    }

    @Override
    public MemberResponse signUp(SignUpRequest request) {
        Email email = new Email(request.email());
        Password password = new Password(request.password());

        if (memberRepositoryPort.existsByEmail(email)) {
            throw new CoreException(CoreErrorType.DUPLICATED_EMAIL);
        }

        PasswordHash passwordHash = passwordEncoderPort.encode(password);
        LocalDateTime now = LocalDateTime.now(clock);
        Member member = Member.register(email, passwordHash, now);
        Member savedMember = memberRepositoryPort.save(member);

        return memberMapper.toResponse(savedMember);
    }
}
