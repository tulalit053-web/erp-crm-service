package com.erp.system.controller;

import com.erp.system.entity.CrmInteractionLog;
import com.erp.system.service.CrmInteractionLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/interaction-logs")
@CrossOrigin(origins = "http://localhost:4200")
public class CrmInteractionLogController {

    @Autowired
    private CrmInteractionLogService logService;

    // Ambil history per Prospek
    // URL: GET http://localhost:8081/api/interaction-logs/lead/{leadId}
    @GetMapping("/lead/{leadId}")
    public ResponseEntity<List<CrmInteractionLog>> getByLead(@PathVariable Integer leadId) {
        List<CrmInteractionLog> logs = logService.getByLeadId(leadId);
        return ResponseEntity.ok(logs);
    }

    // Simpan interaksi baru (Misal setelah sales klik tombol WhatsApp)
    // URL: POST http://localhost:8081/api/interaction-logs
   // @PostMapping
  //  public ResponseEntity<CrmInteractionLog> create(@RequestBody CrmInteractionLog log) {
  //      return ResponseEntity.ok(logService.save(log));
  //  }

    // Hapus log jika ada salah input
    // URL: DELETE http://localhost:8081/api/interaction-logs/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        logService.delete(id);
        return ResponseEntity.noContent().build();
    }
    
    @PostMapping
    public ResponseEntity<CrmInteractionLog> create(@RequestBody CrmInteractionLog log) {
        // Panggil Service-nya Om, karena logic-nya ada di sana
        CrmInteractionLog result = logService.saveLogAndCloseActivity(log);
        return ResponseEntity.ok(result);
    }
}
