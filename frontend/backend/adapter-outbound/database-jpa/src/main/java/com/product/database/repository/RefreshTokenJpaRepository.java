package com.product.database.repository;

import com.product.database.entity.RefreshTokenJpaEntity;
import java.time.LocalDateTime;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface RefreshTokenJpaRepository extends JpaRepository<RefreshTokenJpaEntity, Long> {

    Optional<RefreshTokenJpaEntity> findByTokenHash(String tokenHash);

    @Modifying(clearAutomatically = true)
    @Query("""
        update RefreshTokenJpaEntity token
        set token.revoked = true,
            token.lastUsedAt = :revokedAt
        where token.member.id = :memberId
        """)
    void revokeAllByMemberId(@Param("memberId") Long memberId, @Param("revokedAt") LocalDateTime revokedAt);
}
