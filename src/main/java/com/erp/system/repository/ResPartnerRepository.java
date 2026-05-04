package com.erp.system.repository;

import com.erp.system.entity.ResPartner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResPartnerRepository extends JpaRepository<ResPartner, Integer> {
    
    // Cari semua pelanggan saja
    List<ResPartner> findByIsCustomerTrue();

    // --- REVISI DI SINI ---
    // Cukup gunakan "findByParentId" karena nama field di Entity adalah "parentId"
    List<ResPartner> findByParentId(Integer parentId);
}