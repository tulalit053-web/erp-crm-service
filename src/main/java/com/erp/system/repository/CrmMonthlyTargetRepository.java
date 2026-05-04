package com.erp.system.repository;

import java.util.Optional;
import jakarta.persistence.Column;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.erp.system.entity.CrmMonthlyTarget;
import java.time.LocalTime;
import java.util.List;

public interface CrmMonthlyTargetRepository extends JpaRepository<CrmMonthlyTarget, Integer> {
	Optional<CrmMonthlyTarget> findBySalesperson_UserIdAndTargetMonthAndTargetYear(
	        Integer userId, 
	        Integer targetMonth, 
	        Integer targetYear
	    );
}