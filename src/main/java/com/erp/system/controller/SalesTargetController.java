package com.erp.system.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.erp.system.entity.SalesTarget;
import com.erp.system.service.SalesTargetService;

import java.util.List;

@RestController
@RequestMapping("/api/sales/targets")
@CrossOrigin(origins = "http://localhost:4200") // Sangat disarankan set spesifik ke port Angular Anda
public class SalesTargetController {

    @Autowired
    private SalesTargetService service;

    @GetMapping
    public List<SalesTarget> getAllTargets() {
        // Memanggil lewat Service, bukan Repository
        return service.getAllTargets();
    }

    @PostMapping
    public SalesTarget createTarget(@RequestBody SalesTarget target) {
        // Memanggil lewat Service
        return service.createTarget(target);
    }
    
    @PutMapping("/{id}")
    public SalesTarget updateTarget(@PathVariable Long id, @RequestBody SalesTarget target) {
        return service.updateTarget(id, target);
    }
}