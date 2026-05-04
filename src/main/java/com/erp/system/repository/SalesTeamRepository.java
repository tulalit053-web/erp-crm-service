package com.erp.system.repository;

import com.erp.system.entity.SalesTeam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SalesTeamRepository extends JpaRepository<SalesTeam, Integer> {
    // Bisa ditambahkan query spesifik, misal mencari tim yang aktif saja:
    // List<SalesTeam> findByIsActiveTrue();
}