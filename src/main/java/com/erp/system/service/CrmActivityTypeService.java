package com.erp.system.service;

import com.erp.system.entity.CrmActivityType;
import com.erp.system.repository.CrmActivityTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CrmActivityTypeService {

    @Autowired
    private CrmActivityTypeRepository repository;

    // Mengambil semua data
    public List<CrmActivityType> getAllActivityTypes() {
        return repository.findAll();
    }

    // Menyimpan data baru
    public CrmActivityType createActivityType(CrmActivityType activityType) {
        return repository.save(activityType);
    }
    
    public CrmActivityType updateActivityType(Integer id, CrmActivityType activityTypeDetails) {
        // Cari data lama berdasarkan ID
        CrmActivityType existingType = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tipe Aktivitas tidak ditemukan dengan ID: " + id));
        
        // Timpa dengan data nama yang baru
        existingType.setName(activityTypeDetails.getName());
        
        // Simpan perubahan
        return repository.save(existingType);
    }

    // --- DELETE ---
    public void deleteActivityType(Integer id) {
        repository.deleteById(id);
    }
}