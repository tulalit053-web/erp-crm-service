package com.erp.system.service;

import com.erp.system.entity.SalesTeam;
import com.erp.system.repository.SalesTeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class SalesTeamService {

    @Autowired
    private SalesTeamRepository repository;

    public List<SalesTeam> getAll() { return repository.findAll(); }

    public SalesTeam create(SalesTeam salesTeam) {
        if (salesTeam.getIsActive() == null) salesTeam.setIsActive(true);
        
        // Memastikan nilai uang tidak Null agar aman saat kalkulasi laporan nanti
        if (salesTeam.getMonthlyTarget() == null) salesTeam.setMonthlyTarget(BigDecimal.ZERO);
        if (salesTeam.getCommissionRate() == null) salesTeam.setCommissionRate(BigDecimal.ZERO);
        
        return repository.save(salesTeam);
    }

    public SalesTeam update(Integer id, SalesTeam details) {
        SalesTeam existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tim Sales tidak ditemukan: " + id));
        
        existing.setName(details.getName());
        existing.setTeamLeaderId(details.getTeamLeaderId());
        existing.setDescription(details.getDescription());
        existing.setIsActive(details.getIsActive());
        
        // --- TAMBAHAN FIELD BARU ---
        existing.setRegion(details.getRegion());
        existing.setTeamType(details.getTeamType());
        existing.setMonthlyTarget(details.getMonthlyTarget() != null ? details.getMonthlyTarget() : BigDecimal.ZERO);
        existing.setCommissionRate(details.getCommissionRate() != null ? details.getCommissionRate() : BigDecimal.ZERO);
        
        return repository.save(existing);
    }

    public void delete(Integer id) { repository.deleteById(id); }

}