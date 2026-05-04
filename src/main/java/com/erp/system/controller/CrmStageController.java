package com.erp.system.controller;

import com.erp.system.entity.CrmStage;
import com.erp.system.service.CrmStageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stages")
//@CrossOrigin(origins = "http://localhost:4200")
public class CrmStageController {

    @Autowired
    private CrmStageService service;

    @GetMapping
    public List<CrmStage> getAll() {
        return service.getAllStages();
    }

    @PostMapping
    public CrmStage create(@RequestBody CrmStage stage) {
        return service.createStage(stage);
    }
    
 // Menangkap request PUT /api/stages/{id}
    @PutMapping("/{id}")
    public CrmStage update(@PathVariable Integer id, @RequestBody CrmStage stage) {
        return service.updateStage(id, stage);
    }

    // Menangkap request DELETE /api/stages/{id}
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.deleteStage(id);
    }
}