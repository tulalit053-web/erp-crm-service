package com.erp.system.repository;

import com.erp.system.entity.CrmLeadHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CrmLeadHistoryRepository extends JpaRepository<CrmLeadHistory, Integer> {
    
    // (Opsional) Berjaga-jaga kalau nanti om mau bikin fitur "Lihat Timeline Prospek"
    // Ini akan mengambil history berdasarkan leadId, diurutkan dari yang terbaru
    List<CrmLeadHistory> findByLead_LeadIdOrderByChangedAtDesc(Integer leadId);
}
