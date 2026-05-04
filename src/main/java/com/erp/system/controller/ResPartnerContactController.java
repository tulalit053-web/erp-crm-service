package com.erp.system.controller;

import com.erp.system.entity.ResPartnerContact;
import com.erp.system.service.ResPartnerContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contacts")
@CrossOrigin(origins = "http://localhost:4200") // Sesuaikan port Angular Om
public class ResPartnerContactController {

    @Autowired
    private ResPartnerContactService contactService;

    // URL: GET http://localhost:8081/api/contacts/partner/{id}
    @GetMapping("/partner/{partnerId}")
    public ResponseEntity<List<ResPartnerContact>> getByPartner(@PathVariable Integer partnerId) {
        List<ResPartnerContact> contacts = contactService.getByPartnerId(partnerId);
        return ResponseEntity.ok(contacts);
    }

    // URL: GET http://localhost:8081/api/contacts/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ResPartnerContact> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(contactService.findById(id));
    }

    // URL: POST http://localhost:8081/api/contacts
    @PostMapping
    public ResponseEntity<ResPartnerContact> create(@RequestBody ResPartnerContact contact) {
        return ResponseEntity.ok(contactService.save(contact));
    }

   

    // URL: DELETE http://localhost:8081/api/contacts/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        contactService.delete(id);
        return ResponseEntity.noContent().build();
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ResPartnerContact> update(@PathVariable Integer id, @RequestBody ResPartnerContact details) {
        // Pastikan record ada di DB
        ResPartnerContact existing = contactService.findById(id);
        
        existing.setName(details.getName());
        existing.setJobTitle(details.getJobTitle());
        existing.setEmail(details.getEmail());
        existing.setPhone(details.getPhone());
        existing.setIsPrimary(details.getIsPrimary());
        
        // Logika tambahan: Jangan biarkan partner_id berubah lewat update kontak 
        // kecuali memang itu tujuannya. Biasanya kontak tidak pindah perusahaan.

        return ResponseEntity.ok(contactService.save(existing));
    }
}