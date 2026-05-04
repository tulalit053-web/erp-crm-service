package com.erp.system.service;


import com.erp.system.dto.EmailRequest;

import com.erp.system.entity.CrmInteractionLog;
import com.erp.system.repository.CrmInteractionLogRepository;

import jakarta.mail.internet.MimeMessage;

// ... (import entity Lead dan User sesuai package Anda)
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;

@Service
public class EmailIntegrationService {

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private CrmInteractionLogRepository interactionLogRepository;

    @Transactional
    public void sendAndLogEmail(String to, String subject, String body, Long leadId, Long userId, MultipartFile file) throws Exception {
        // 1. Proses Kirim Email (Tetap seperti sebelumnya)
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);
        helper.setTo(to);
        helper.setSubject(subject);
        helper.setText(body);

        if (file != null && !file.isEmpty()) {
            helper.addAttachment(file.getOriginalFilename(), new ByteArrayResource(file.getBytes()));
        }
        mailSender.send(message);

        // 2. SIMPAN KE DATABASE (Beneran disimpan filenya)
        CrmInteractionLog log = new CrmInteractionLog();
        log.setInteractionType("Email");
        log.setInteractionDate(LocalDateTime.now());
        log.setNote("SUBJECT: " + subject + "\n\n" + body);
        
        // Simpan binary filenya di sini
        if (file != null && !file.isEmpty()) {
            log.setAttachmentName(file.getOriginalFilename());
            log.setAttachmentData(file.getBytes()); // Filenya "nyangkut" di DB sekarang
        }
        
        interactionLogRepository.save(log);
    }
    
    
}
