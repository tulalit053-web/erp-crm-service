package com.erp.system.repository;

import com.erp.system.entity.CrmCompetitor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CrmCompetitorRepository extends JpaRepository<CrmCompetitor, Integer> {
    // Fungsi standar bawaan JPA sudah cukup untuk tabel master ini
}