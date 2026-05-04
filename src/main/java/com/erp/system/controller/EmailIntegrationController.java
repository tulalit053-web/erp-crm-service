package com.erp.system.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.erp.system.dto.EmailRequest;
import com.erp.system.entity.CrmInteractionLog;
import com.erp.system.repository.CrmInteractionLogRepository;
import com.erp.system.service.EmailIntegrationService;

import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

@RestController
@RequestMapping("/api/crm/emails")
@CrossOrigin(origins = "http://localhost:4200", allowCredentials = "true")
public class EmailIntegrationController {

    @Autowired
    private EmailIntegrationService emailService;
    
    @Autowired
    private CrmInteractionLogRepository interactionLogRepository;

    @PostMapping(value = "/send", consumes = {"multipart/form-data"})
    public ResponseEntity<?> sendEmail(
        @RequestParam("to") String to,
        @RequestParam("subject") String subject,
        @RequestParam("body") String body,
        @RequestParam("leadId") Long leadId,
        @RequestParam("userId") Long userId,
        @RequestPart(value = "file", required = false) MultipartFile file
    ) {
        try {
            emailService.sendAndLogEmail(to, subject, body, leadId, userId, file);
            return ResponseEntity.ok().body("{\"message\": \"Email + Lampiran berhasil dikirim!\"}");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }
    
    @GetMapping("/download/{logId}")
    public ResponseEntity<Resource> downloadAttachment(@PathVariable Integer logId) {
        CrmInteractionLog log = interactionLogRepository.findById(logId)
                .orElseThrow(() -> new RuntimeException("Log tidak ditemukan"));

        if (log.getAttachmentData() == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + log.getAttachmentName() + "\"")
                .body(new ByteArrayResource(log.getAttachmentData()));
    }
}
