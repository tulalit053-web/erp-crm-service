package com.erp.system.repository;

import com.erp.system.entity.UtmCampaign;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UtmCampaignRepository extends JpaRepository<UtmCampaign, Integer> {
    
    // Pencarian spesifik berdasarkan nama kampanye yang unik
    Optional<UtmCampaign> findByName(String name);
}