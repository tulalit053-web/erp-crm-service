package com.erp.system.repository;

import java.math.BigDecimal;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.erp.system.entity.SalesTarget;

@Repository
public interface SalesTargetRepository extends JpaRepository<SalesTarget, Long> {
	
	@Query("SELECT s.targetAmount FROM SalesTarget s WHERE s.salesperson.userId = :userId AND s.period = :period")
    BigDecimal findTargetAmountByUserIdAndPeriod(@Param("userId") Long userId, @Param("period") String period);
}
