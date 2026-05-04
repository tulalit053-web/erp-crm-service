package com.erp.system.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.erp.system.entity.HrEmployee;
import com.erp.system.repository.HrEmployeeRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HrEmployeeService {

    private final HrEmployeeRepository employeeRepository;

    public List<HrEmployee> findAll() {
        return employeeRepository.findAll();
    }

    public List<HrEmployee> findSalesOnly() {
        return employeeRepository.findByIsSalesTrue();
    }

    public HrEmployee findById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    public HrEmployee save(HrEmployee employee) {
        return employeeRepository.save(employee);
    }

    public void delete(Long id) {
        employeeRepository.deleteById(id);
    }
}
