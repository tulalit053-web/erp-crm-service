package com.erp.system.repository;

import com.erp.system.entity.ResCurrency;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ResCurrencyRepository extends JpaRepository<ResCurrency, Integer> {
    
    // Fungsi khusus: Mencari mata uang langsung berdasarkan kode namanya (misal: "IDR")
    Optional<ResCurrency> findByName(String name);
}