package com.erp.system.repository;

import com.erp.system.entity.CrmLeadSource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CrmLeadSourceRepository extends JpaRepository<CrmLeadSource, Integer> {
    // JpaRepository sudah otomatis menyediakan fitur findAll, save, findById, dan deleteById
	
	
}