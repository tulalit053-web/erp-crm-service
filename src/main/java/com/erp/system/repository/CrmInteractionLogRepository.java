package com.erp.system.repository;

import com.erp.system.entity.CrmInteractionLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CrmInteractionLogRepository extends JpaRepository<CrmInteractionLog, Integer> {
    
    // Fungsi untuk mengambil riwayat interaksi berdasarkan Lead ID 
    // Diurutkan dari yang paling baru (Descending)
    List<CrmInteractionLog> findByLead_LeadIdOrderByInteractionDateDesc(Integer leadId);
}
