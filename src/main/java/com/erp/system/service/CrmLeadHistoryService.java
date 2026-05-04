package com.erp.system.service;

import com.erp.system.entity.CrmLeadHistory;
import com.erp.system.repository.CrmLeadHistoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CrmLeadHistoryService {

    @Autowired
    private CrmLeadHistoryRepository historyRepository;

    // Mengambil riwayat berdasarkan ID Prospek, diurutkan dari yang paling baru
    public List<CrmLeadHistory> getHistoryByLeadId(Integer leadId) {
        return historyRepository.findByLead_LeadIdOrderByChangedAtDesc(leadId);
    }
}
