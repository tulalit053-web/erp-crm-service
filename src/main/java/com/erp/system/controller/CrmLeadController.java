package com.erp.system.controller;

import com.erp.system.dto.LeadStageUpdateDTO;
import com.erp.system.entity.CrmLead;
import com.erp.system.entity.CrmLeadHistory;
import com.erp.system.entity.CrmLeadSource;
import com.erp.system.entity.ResUsers;
import com.erp.system.service.CrmLeadHistoryService;
import com.erp.system.service.CrmLeadService; // Pastikan import service yang benar
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/leads") // Endpoint untuk Prospek Utama
@CrossOrigin(origins = "http://localhost:4200")
public class CrmLeadController {

    @Autowired
    private CrmLeadService service; // Memanggil Service Prospek
    
    @Autowired
    private CrmLeadHistoryService historyService;
    
    @GetMapping
    public List<CrmLead> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CrmLead> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public CrmLead create(@RequestBody CrmLead lead) {
        return service.create(lead);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CrmLead> update(@PathVariable Integer id, @RequestBody CrmLead lead) {
        return ResponseEntity.ok(service.update(id, lead));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
    
    @PatchMapping("/{id}/update-stage")
    public ResponseEntity<CrmLead> updateStage(
            @PathVariable Integer id, 
            @RequestBody LeadStageUpdateDTO dto) {
        
        // Sekarang kita lempar juga deskripsinya ke Service
        CrmLead updatedLead = service.updateLeadStage(id, dto.getStageId(), dto.getDescription());
        return ResponseEntity.ok(updatedLead);
    }

    // FUNGSI BARU UNTUK MELIHAT JEJAK REKAM (HISTORY)
    // URL: GET http://localhost:8081/api/leads/{id}/history
    @GetMapping("/{id}/history")
    public ResponseEntity<List<CrmLeadHistory>> getLeadHistory(@PathVariable Integer id) {
        List<CrmLeadHistory> histories = historyService.getHistoryByLeadId(id);
        return ResponseEntity.ok(histories);
    }
    
   /* @GetMapping("/kanban")
    public List<CrmLead> getAllLeads() {
        // REVISI: Gunakan service.getAll() karena itu nama fungsi asli di Service om
        return service.getAll(); 
    }*/
    
    @GetMapping("/kanban")
    public ResponseEntity<List<CrmLead>> getAllLeads() {
        List<CrmLead> leads = service.getAll(); 
        return ResponseEntity.ok(leads); // Gunakan ResponseEntity agar header-nya jelas JSON
    }
    
    @GetMapping("/sales-users")
    public List<ResUsers> getSalesUsers() {
        return service.getSalesUsers();
    }

    @GetMapping("/sources")
    public List<CrmLeadSource> getAllSources() {
        return service.getAllSources();
    }
    
}