package com.erp.system.controller;

import com.erp.system.entity.CrmLeadSource;
import com.erp.system.service.CrmLeadSourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lead-sources")
public class CrmLeadSourceController {

    @Autowired
    private CrmLeadSourceService service;

    // Mengambil semua data sumber prospek
    @GetMapping
    public List<CrmLeadSource> getAll() {
        return service.getAllLeadSources();
    }

    // Menyimpan sumber prospek baru
    @PostMapping
    public CrmLeadSource create(@RequestBody CrmLeadSource leadSource) {
        return service.createLeadSource(leadSource);
    }

    // Mengupdate sumber prospek berdasarkan ID
    @PutMapping("/{id}")
    public CrmLeadSource update(@PathVariable Integer id, @RequestBody CrmLeadSource leadSource) {
        return service.updateLeadSource(id, leadSource);
    }

    // Menghapus sumber prospek berdasarkan ID
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.deleteLeadSource(id);
    }
}