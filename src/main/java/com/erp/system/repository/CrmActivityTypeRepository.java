package com.erp.system.repository;

import com.erp.system.entity.CrmActivityType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CrmActivityTypeRepository extends JpaRepository<CrmActivityType, Integer> {
    // Anda bisa menambahkan query kustom di sini nanti jika perlu
}