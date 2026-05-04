package com.erp.system.service;

import com.erp.system.entity.UtmMedium;
import com.erp.system.repository.UtmMediumRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UtmMediumService {

    @Autowired
    private UtmMediumRepository repository;

    public List<UtmMedium> getAllMediums() {
        return repository.findAll();
    }

    public Optional<UtmMedium> getMediumByName(String name) {
        return repository.findByName(name);
    }

    public UtmMedium createMedium(UtmMedium medium) {
        // Biasakan menyimpan format utm dalam huruf kecil (lowercase) agar seragam
        if (medium.getName() != null) {
            medium.setName(medium.getName().toLowerCase());
        }
        return repository.save(medium);
    }
    
    public UtmMedium update(Integer id, UtmMedium details) {
        UtmMedium existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("UTM Medium tidak ditemukan: " + id));
        
        existing.setName(details.getName());
        existing.setDescription(details.getDescription());
        existing.setIsActive(details.getIsActive());
        
        return repository.save(existing);
    }

    public void delete(Integer id) { repository.deleteById(id); }
}