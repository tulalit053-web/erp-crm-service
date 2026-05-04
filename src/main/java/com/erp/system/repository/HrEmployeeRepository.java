package com.erp.system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erp.system.entity.HrEmployee;
import java.util.List;

public interface HrEmployeeRepository extends JpaRepository<HrEmployee, Long> {

    List<HrEmployee> findByIsSalesTrue();

}