package com.erp.system.controller;

import com.erp.system.entity.CrmActivityType;
import com.erp.system.entity.CrmLostReason;
import com.erp.system.service.CrmLostReasonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lost-reasons")
public class CrmLostReasonController {

    @Autowired
    private CrmLostReasonService service;

    @GetMapping
    public List<CrmLostReason> getAll() {
        return service.getAllLostReasons();
    }

    @PostMapping
    public CrmLostReason create(@RequestBody CrmLostReason reason) {
        return service.createLostReason(reason);
    }
    
    @PutMapping("/{id}")
    public CrmLostReason update(@PathVariable Integer id, @RequestBody CrmLostReason lostreason) {
        return service.updateLostreason(id, lostreason);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.deleteLostReason(id);
    }
}