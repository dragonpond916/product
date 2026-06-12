package com.product.port;

import com.product.member.Email;
import com.product.member.Member;
import com.product.member.MemberId;
import java.util.Optional;

public interface MemberRepositoryPort {

    boolean existsByEmail(Email email);

    Optional<Member> findByEmail(Email email);

    Optional<Member> findById(MemberId memberId);

    Member save(Member member);
}
