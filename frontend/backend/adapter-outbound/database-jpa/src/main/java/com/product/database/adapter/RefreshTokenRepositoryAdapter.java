package com.product.database.adapter;

import com.product.auth.RefreshToken;
import com.product.auth.TokenHash;
import com.product.database.entity.MemberJpaEntity;
import com.product.database.mapper.RefreshTokenJpaMapper;
import com.product.database.repository.MemberJpaRepository;
import com.product.database.repository.RefreshTokenJpaRepository;
import com.product.member.MemberId;
import com.product.port.RefreshTokenRepositoryPort;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Optional;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class RefreshTokenRepositoryAdapter implements RefreshTokenRepositoryPort {

    private final RefreshTokenJpaRepository refreshTokenJpaRepository;
    private final MemberJpaRepository memberJpaRepository;
    private final RefreshTokenJpaMapper refreshTokenJpaMapper;

    public RefreshTokenRepositoryAdapter(
        RefreshTokenJpaRepository refreshTokenJpaRepository,
        MemberJpaRepository memberJpaRepository,
        RefreshTokenJpaMapper refreshTokenJpaMapper
    ) {
        this.refreshTokenJpaRepository = Objects.requireNonNull(refreshTokenJpaRepository, "refreshTokenJpaRepository must not be null");
        this.memberJpaRepository = Objects.requireNonNull(memberJpaRepository, "memberJpaRepository must not be null");
        this.refreshTokenJpaMapper = Objects.requireNonNull(refreshTokenJpaMapper, "refreshTokenJpaMapper must not be null");
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<RefreshToken> findByTokenHash(TokenHash tokenHash) {
        return refreshTokenJpaRepository.findByTokenHash(tokenHash.value())
            .map(refreshTokenJpaMapper::toDomain);
    }

    @Override
    @Transactional
    public RefreshToken save(RefreshToken refreshToken) {
        MemberJpaEntity member = memberJpaRepository.getReferenceById(refreshToken.memberId().value());

        return refreshTokenJpaMapper.toDomain(
            refreshTokenJpaRepository.save(refreshTokenJpaMapper.toEntity(refreshToken, member))
        );
    }

    @Override
    @Transactional
    public void revokeAllByMemberId(MemberId memberId, LocalDateTime revokedAt) {
        refreshTokenJpaRepository.revokeAllByMemberId(memberId.value(), revokedAt);
    }
}
