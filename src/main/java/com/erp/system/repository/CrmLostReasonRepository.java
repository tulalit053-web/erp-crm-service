package com.erp.system.repository;

import com.erp.system.entity.CrmLostReason;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CrmLostReasonRepository extends JpaRepository<CrmLostReason, Integer> {
    // Cukup menggunakan fungsi bawaan JpaRepository
}