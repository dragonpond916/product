package com.product.database.repository;

import com.product.database.entity.CreditReportJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CreditReportJpaRepository extends JpaRepository<CreditReportJpaEntity, String> {
}
