package com.erp.system.repository;

import com.erp.system.entity.CrmStage;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CrmStageRepository extends JpaRepository<CrmStage, Integer> {
    // Siap untuk ditambahkan custom query nanti jika dibutuhkan, 
    // misalnya: List<CrmStage> findByIsWonTrue();
	List<CrmStage> findAllByOrderBySequenceAsc();

}