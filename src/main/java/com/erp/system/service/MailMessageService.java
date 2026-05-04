package com.erp.system.service;

import com.erp.system.entity.MailMessage;
import com.erp.system.repository.MailMessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MailMessageService {

    @Autowired
    private MailMessageRepository repository;

    // --- TAMBAHKAN FUNGSI INI UNTUK TESTING BROWSER ---
    public List<MailMessage> getAllMessages() {
        return repository.findAll();
    }

    public List<MailMessage> getMessagesForRecord(String resModel, Integer resId) {
        return repository.findByResModelAndResIdOrderByCreatedAtDesc(resModel, resId);
    }

    public MailMessage createMessage(MailMessage message) {
        return repository.save(message);
    }
}