package com.erp.system.repository;

import com.erp.system.entity.ResPartnerCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResPartnerCategoryRepository extends JpaRepository<ResPartnerCategory, Integer> {
    // Menggunakan fungsi standar JpaRepository (findAll, save, delete)
}
