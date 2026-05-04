package com.erp.system.controller;

import com.erp.system.entity.MailMessage;
import com.erp.system.service.MailMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/messages")
public class MailMessageController {

    @Autowired
    private MailMessageService service;

    // --- TAMBAHKAN FUNGSI INI ---
    @GetMapping
    public List<MailMessage> getAll() {
        return service.getAllMessages();
    }

    @GetMapping("/record/{resModel}/{resId}")
    public List<MailMessage> getByRecord(
            @PathVariable String resModel, 
            @PathVariable Integer resId) {
        return service.getMessagesForRecord(resModel, resId);
    }

    @PostMapping
    public MailMessage create(@RequestBody MailMessage message) {
        return service.createMessage(message);
    }
}