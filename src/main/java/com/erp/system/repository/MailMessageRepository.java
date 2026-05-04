package com.erp.system.repository;

import com.erp.system.entity.MailMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MailMessageRepository extends JpaRepository<MailMessage, Integer> {
    
    // Tarik semua pesan/komentar yang menempel pada dokumen tertentu (misal: crm_lead ID 10)
    // Diurutkan dari yang terbaru (Descending) ke terlama
    List<MailMessage> findByResModelAndResIdOrderByCreatedAtDesc(String resModel, Integer resId);
}