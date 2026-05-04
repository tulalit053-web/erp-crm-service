package com.erp.system.repository;

import com.erp.system.entity.CrmLead;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface CrmLeadRepository extends JpaRepository<CrmLead, Integer> {
    
    // Cari Leads berdasarkan tahapan (Stage) tertentu
    List<CrmLead> findByStage_StageId(Integer stageId);

    // Cari Leads yang ditugaskan ke tim Sales tertentu
    List<CrmLead> findBySalesTeam_TeamId(Integer teamId);

    // Cari Leads milik pelanggan tertentu
    List<CrmLead> findByPartner_PartnerId(Integer partnerId);

    // --- QUERY DASHBOARD (Murni menggunakan kolom crm_lead) ---
    
    // 1. Menghitung total prospek aktif (Belum ditutup & Belum gagal)
    @Query("SELECT COUNT(l) FROM CrmLead l WHERE l.isActive = true AND l.dateClosed IS NULL AND l.lostReason IS NULL")
    Long countActiveLeads();

    // 2. Menjumlahkan potensi uang dari prospek aktif (COALESCE mencegah return NULL jika data kosong)
    @Query("SELECT COALESCE(SUM(l.expectedRevenue), 0) FROM CrmLead l WHERE l.isActive = true AND l.dateClosed IS NULL AND l.lostReason IS NULL")
    BigDecimal sumExpectedRevenueForActiveLeads();

    // --- REVISI UNTUK STATISTIK ---
    
    // Hitung total lead yang masih aktif (untuk rasio)
    long countByIsActiveTrue();

    // 2. Hitung lead AKTIF milik USER tertentu (Berdasarkan field 'salesperson')
    long countByIsActiveTrueAndSalesperson_UserId(Integer userId);

    // 3. Hitung lead berdasarkan NAMA STAGE (Contoh: "WON" atau "LOST")
    long countByStage_NameIgnoreCase(String stageName);
    
    
}