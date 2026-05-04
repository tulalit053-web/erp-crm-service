package com.erp.system.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.erp.system.entity.SalesTarget;
import com.erp.system.repository.SalesTargetRepository;

import java.util.List;

@Service
public class SalesTargetService {

    @Autowired
    private SalesTargetRepository repository;

    // Mengambil semua data target penjualan
    public List<SalesTarget> getAllTargets() {
        return repository.findAll();
    }

    // Menyimpan data target penjualan baru
    @Transactional
    public SalesTarget createTarget(SalesTarget target) {
        /* * Di sini adalah tempat yang tepat untuk menaruh business logic.
         * Misalnya, sebelum save, kita bisa cek apakah Salesperson tersebut 
         * sudah punya target di periode yang sama untuk mencegah duplikasi.
         */
        
        return repository.save(target);
    }
    
    @Transactional
    public SalesTarget updateTarget(Long id, SalesTarget updatedTarget) {
        return repository.findById(id).map(target -> {
            target.setPeriod(updatedTarget.getPeriod());
            target.setTargetAmount(updatedTarget.getTargetAmount());
            target.setNotes(updatedTarget.getNotes());
            target.setSalesperson(updatedTarget.getSalesperson());
            return repository.save(target);
        }).orElseThrow(() -> new RuntimeException("Target tidak ditemukan dengan ID: " + id));
    }
}