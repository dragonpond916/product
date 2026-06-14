package com.product.database.repository;

import com.product.database.entity.CreditReportJpaEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CreditReportJpaRepository extends JpaRepository<CreditReportJpaEntity, String> {

    Optional<CreditReportJpaEntity> findByIdAndMember_Id(String id, Long memberId);
}
