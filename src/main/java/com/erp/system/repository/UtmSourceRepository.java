package com.erp.system.repository;

import com.erp.system.entity.UtmSource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UtmSourceRepository extends JpaRepository<UtmSource, Integer> {
    
    // Pencarian spesifik berdasarkan nama source (misal: "facebook")
    Optional<UtmSource> findByName(String name);
}