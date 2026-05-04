package com.erp.system.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.erp.system.entity.HrEmployee;
import com.erp.system.service.HrEmployeeService;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class HrEmployeeController {

    private final HrEmployeeService employeeService;

    @GetMapping
    public List<HrEmployee> getAll() {
        return employeeService.findAll();
    }

    @GetMapping("/sales")
    public List<HrEmployee> getSalesOnly() {
        return employeeService.findSalesOnly();
    }

    @GetMapping("/{id}")
    public HrEmployee getById(@PathVariable Long id) {
        return employeeService.findById(id);
    }

    @PostMapping
    public HrEmployee create(@RequestBody HrEmployee employee) {
        return employeeService.save(employee);
    }

    @PutMapping("/{id}")
    public HrEmployee update(@PathVariable Long id, @RequestBody HrEmployee employee) {
        employee.setEmployeeId(id);
        return employeeService.save(employee);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        employeeService.delete(id);
    }
}
