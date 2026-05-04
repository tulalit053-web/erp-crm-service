package com.erp.system.repository;

import com.erp.system.entity.ResPartnerContact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ResPartnerContactRepository extends JpaRepository<ResPartnerContact, Integer> {
    
    // Fungsi untuk mengambil semua kontak yang dimiliki oleh satu Partner tertentu
    List<ResPartnerContact> findByPartnerPartnerId(Integer partnerId);
}