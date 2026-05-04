package com.erp.system.service;

import com.erp.system.entity.CrmStage;
import com.erp.system.repository.CrmStageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CrmStageService {

    @Autowired
    private CrmStageRepository repository;

    // Menampilkan semua tahap (stage)
   // public List<CrmStage> getAllStages() {
   //     return repository.findAll();
    //}

    // Menyimpan tahap (stage) baru
    public CrmStage createStage(CrmStage stage) {
        return repository.save(stage);
    }
    
    public CrmStage updateStage(Integer id, CrmStage stageDetails) {
        // Cari data lama berdasarkan ID
        CrmStage existingStage = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Stage tidak ditemukan dengan ID: " + id));
        
        // Timpa dengan data baru dari Angular
        existingStage.setName(stageDetails.getName());
        existingStage.setIsWon(stageDetails.getIsWon()); // Pastikan field ini sesuai dengan penamaan di Entity Anda
        
        // Simpan kembali ke database
        return repository.save(existingStage);
    }

    // Menghapus tahap (Delete)
    public void deleteStage(Integer id) {
        repository.deleteById(id);
    }
    
    public List<CrmStage> getAllStages() {
        return repository.findAllByOrderBySequenceAsc();
    }
}