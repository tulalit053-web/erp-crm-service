package com.erp.system.service;

import com.erp.system.entity.UtmSource;
import com.erp.system.repository.UtmSourceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UtmSourceService {

    @Autowired
    private UtmSourceRepository repository;

    public List<UtmSource> getAllSources() {
        return repository.findAll();
    }

    public Optional<UtmSource> getSourceByName(String name) {
        return repository.findByName(name);
    }

    public UtmSource createSource(UtmSource source) {
        // Memaksa huruf kecil untuk standarisasi parameter UTM
        if (source.getName() != null) {
            source.setName(source.getName().toLowerCase());
        }
        return repository.save(source);
    }
   
    public UtmSource update(Integer id, UtmSource details) {
        UtmSource existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("UTM Source tidak ditemukan: " + id));
        
        existing.setName(details.getName());
        existing.setDescription(details.getDescription());
        existing.setIsActive(details.getIsActive());
        
        return repository.save(existing);
    }

    public void delete(Integer id) { repository.deleteById(id); }
}