package com.erp.system.service;


import com.erp.system.entity.CrmLead;
import com.erp.system.entity.CrmLeadHistory;
import com.erp.system.entity.CrmLeadSource;
import com.erp.system.entity.CrmStage;
import com.erp.system.entity.ResUsers;
import com.erp.system.entity.CrmCompetitor;
import com.erp.system.repository.CrmLeadRepository;
import com.erp.system.repository.CrmLeadSourceRepository;
import com.erp.system.repository.CrmStageRepository;
import com.erp.system.repository.ResUsersRepository;
import com.erp.system.repository.CrmCompetitorRepository;
import com.erp.system.repository.CrmLeadHistoryRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class CrmLeadService {

    @Autowired
    private CrmLeadRepository repository;
    
    @Autowired
    private CrmStageRepository stageRepository;
    
    @Autowired
    private CrmLeadHistoryRepository historyRepository;
    
    @Autowired
    private ResUsersRepository userRepository;

    @Autowired
    private CrmLeadSourceRepository sourceRepository;

    public List<CrmLead> getAll() { 
        return repository.findAll(); 
    }

    public CrmLead findById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lead ID " + id + " tidak ditemukan"));
    }

    @Transactional
    public CrmLead create(CrmLead lead) {
        // Inisialisasi nilai default jika kosong
        if (lead.getExpectedRevenue() == null) lead.setExpectedRevenue(BigDecimal.ZERO);
        if (lead.getProbability() == null) lead.setProbability(BigDecimal.ZERO);
        if (lead.getPriority() == null) lead.setPriority(0);
        if (lead.getType() == null) lead.setType("lead");
        
        return repository.save(lead);
    }

    @Transactional
    public CrmLead update(Integer id, CrmLead details) {
        CrmLead existing = findById(id);
        
        // Update Data Dasar
        existing.setName(details.getName());
        existing.setType(details.getType());
        existing.setContactName(details.getContactName());
        existing.setEmailFrom(details.getEmailFrom());
        existing.setPhone(details.getPhone());
        existing.setDescription(details.getDescription());
        existing.setIsActive(details.getIsActive());
        existing.setContactPhone(details.getContactPhone());
        // Update Nilai & Prioritas
        existing.setExpectedRevenue(details.getExpectedRevenue());
        existing.setProbability(details.getProbability());
        existing.setPriority(details.getPriority());
        existing.setDateDeadline(details.getDateDeadline());
        existing.setDateClosed(details.getDateClosed());

        // Update Relasi Objek (Sesuai Entity Kamu)
        existing.setPartner(details.getPartner());
        existing.setStage(details.getStage());
        existing.setSalesTeam(details.getSalesTeam());
        existing.setCurrency(details.getCurrency());
        existing.setCampaign(details.getCampaign());
        existing.setSource(details.getSource());
        existing.setMedium(details.getMedium());
        existing.setLostReason(details.getLostReason());
        existing.setSalesperson(details.getSalesperson());
        // ManyToMany Competitors
        existing.setCompetitors(details.getCompetitors());
        
        return repository.save(existing);
    }

    @Transactional
    public void delete(Integer id) {
        repository.deleteById(id);
    }
    
    @Transactional
    public CrmLead updateLeadStage(Integer leadId, Integer newStageId, String description) {
        
        // 1. Cari data Lead-nya
        CrmLead lead = repository.findById(leadId)
                .orElseThrow(() -> new RuntimeException("Lead tidak ditemukan dengan ID: " + leadId));

        // 2. Simpan referensi Stage Lama sebelum ditimpa
        CrmStage oldStage = lead.getStage();

        // 3. Cari data Stage tujuannya
        CrmStage newStage = stageRepository.findById(newStageId)
                .orElseThrow(() -> new RuntimeException("Stage tidak ditemukan dengan ID: " + newStageId));

        // 4. Ubah Stage-nya
        lead.setStage(newStage);

        // 5. Update Probability jika WON
        if (Boolean.TRUE.equals(newStage.getIsWon())) {
            lead.setProbability(BigDecimal.valueOf(100)); 
        }

        // 6. Simpan perubahan ke tabel crm_lead
        CrmLead updatedLead = repository.save(lead);

        // ==========================================================
        // 7. INSERT KE TABEL HISTORY
        // ==========================================================
        CrmLeadHistory history = new CrmLeadHistory();
        history.setLead(updatedLead);
        history.setOldStage(oldStage);
        history.setNewStage(newStage);
        history.setDescription(description); // Dari parameter inputan Angular
        
        historyRepository.save(history); // Simpan jejaknya!

        return updatedLead;
    }
    
 
    public List<CrmLeadSource> getAllSources() {
        return sourceRepository.findAll();
    }
    
    public List<ResUsers> getSalesUsers() {
        return userRepository.findActiveSalesUsers();
    }
    
   /*sebelum ada history  @Transactional
    public CrmLead updateLeadStage(Integer leadId, Integer newStageId) {
        
        CrmLead lead = repository.findById(leadId)
                .orElseThrow(() -> new RuntimeException("Lead tidak ditemukan dengan ID: " + leadId));

        CrmStage newStage = stageRepository.findById(newStageId)
                .orElseThrow(() -> new RuntimeException("Stage tidak ditemukan dengan ID: " + newStageId));

        lead.setStage(newStage);

        // REVISI: Gunakan BigDecimal.valueOf(100) atau new BigDecimal("100")
        if (Boolean.TRUE.equals(newStage.getIsWon())) {
            lead.setProbability(BigDecimal.valueOf(100)); 
        }

        return repository.save(lead);
    }
    
    public List<CrmLead> getAllLeads() {
        return repository.findAll();
    }*/

}