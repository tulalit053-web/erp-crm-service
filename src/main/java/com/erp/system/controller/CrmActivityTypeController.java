package com.erp.system.controller;

import com.erp.system.entity.CrmActivityType;
import com.erp.system.service.CrmActivityTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activity-types") // Ini akan menjadi URL endpoint Anda
public class CrmActivityTypeController {

    @Autowired
    private CrmActivityTypeService service;

    // Endpoint untuk GET data (Membaca)
    @GetMapping
    public List<CrmActivityType> getAll() {
        return service.getAllActivityTypes();
    }

    // Endpoint untuk POST data (Membuat Baru)
    @PostMapping
    public CrmActivityType create(@RequestBody CrmActivityType activityType) {
        return service.createActivityType(activityType);
    }
    
    @PutMapping("/{id}")
    public CrmActivityType update(@PathVariable Integer id, @RequestBody CrmActivityType activityType) {
        return service.updateActivityType(id, activityType);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.deleteActivityType(id);
    }
}