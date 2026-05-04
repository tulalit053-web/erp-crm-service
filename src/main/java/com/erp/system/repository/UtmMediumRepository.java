package com.erp.system.repository;

import com.erp.system.entity.UtmMedium;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UtmMediumRepository extends JpaRepository<UtmMedium, Integer> {
    
    // Pencarian berdasarkan nama medium (misal: "cpc")
    Optional<UtmMedium> findByName(String name);
}