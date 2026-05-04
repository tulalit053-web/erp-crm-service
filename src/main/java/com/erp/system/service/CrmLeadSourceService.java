package com.erp.system.service;

import com.erp.system.entity.CrmLeadSource;
import com.erp.system.repository.CrmLeadSourceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CrmLeadSourceService {

    @Autowired
    private CrmLeadSourceRepository repository;

    // --- READ: Ambil semua data ---
    public List<CrmLeadSource> getAllLeadSources() {
        return repository.findAll();
    }

    // --- CREATE: Simpan data baru ---
    public CrmLeadSource createLeadSource(CrmLeadSource leadSource) {
        return repository.save(leadSource);
    }

    // --- UPDATE: Perbarui data lama ---
    public CrmLeadSource updateLeadSource(Integer id, CrmLeadSource leadSourceDetails) {
        CrmLeadSource existingSource = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sumber Prospek tidak ditemukan dengan ID: " + id));
        
        existingSource.setName(leadSourceDetails.getName());
        
        return repository.save(existingSource);
    }

    // --- DELETE: Hapus data ---
    public void deleteLeadSource(Integer id) {
        repository.deleteById(id);
    }
}