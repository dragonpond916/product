package com.product.database.adapter;

import com.product.database.mapper.MemberJpaMapper;
import com.product.database.repository.MemberJpaRepository;
import com.product.member.Email;
import com.product.member.Member;
import com.product.member.MemberId;
import com.product.port.MemberRepositoryPort;
import java.util.Objects;
import java.util.Optional;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class MemberRepositoryAdapter implements MemberRepositoryPort {

    private final MemberJpaRepository memberJpaRepository;
    private final MemberJpaMapper memberJpaMapper;

    public MemberRepositoryAdapter(
        MemberJpaRepository memberJpaRepository,
        MemberJpaMapper memberJpaMapper
    ) {
        this.memberJpaRepository = Objects.requireNonNull(memberJpaRepository, "memberJpaRepository must not be null");
        this.memberJpaMapper = Objects.requireNonNull(memberJpaMapper, "memberJpaMapper must not be null");
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByEmail(Email email) {
        return memberJpaRepository.existsByEmail(email.value());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Member> findByEmail(Email email) {
        return memberJpaRepository.findByEmail(email.value())
            .map(memberJpaMapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Member> findById(MemberId memberId) {
        return memberJpaRepository.findById(memberId.value())
            .map(memberJpaMapper::toDomain);
    }

    @Override
    @Transactional
    public Member save(Member member) {
        return memberJpaMapper.toDomain(
            memberJpaRepository.save(memberJpaMapper.toEntity(member))
        );
    }
}
