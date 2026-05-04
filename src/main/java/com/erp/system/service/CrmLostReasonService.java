package com.erp.system.service;


import com.erp.system.entity.CrmLostReason;
import com.erp.system.repository.CrmLostReasonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CrmLostReasonService {

    @Autowired
    private CrmLostReasonRepository repository;

    public List<CrmLostReason> getAllLostReasons() {
        return repository.findAll();
    }

    public CrmLostReason createLostReason(CrmLostReason reason) {
        return repository.save(reason);
    }
    
    public CrmLostReason updateLostreason(Integer id, CrmLostReason lostreasonDetails) {
        // Cari data lama berdasarkan ID
    	CrmLostReason existingReason = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lost reason tidak ditemukan dengan ID: " + id));
        
        // Timpa dengan data nama yang baru
    	existingReason.setName(lostreasonDetails.getName());
    	existingReason.setIsActive(lostreasonDetails.getIsActive());
    	existingReason.setDescription(lostreasonDetails.getDescription());
        
        // Simpan perubahan
        return repository.save(existingReason);
    }

    // --- DELETE ---
    public void deleteLostReason(Integer id) {
        repository.deleteById(id);
    }
}