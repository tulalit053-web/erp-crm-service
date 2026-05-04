package com.erp.system.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.erp.system.entity.HrJob;

public interface HrJobRepository extends JpaRepository<HrJob, Long> {
}