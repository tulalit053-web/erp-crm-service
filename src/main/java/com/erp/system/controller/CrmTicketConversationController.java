package com.erp.system.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.erp.system.entity.CrmTicketConversation;
import com.erp.system.service.CrmTicketConversationService;

import java.util.List;

@RestController
@RequestMapping("/api/crm/tickets") // Kita buat child dari tickets agar alurnya jelas
@CrossOrigin(origins = "http://localhost:4200", allowCredentials = "true")
public class CrmTicketConversationController {

    @Autowired
    private CrmTicketConversationService conversationService;

    // Ambil semua percakapan di dalam satu tiket
    @GetMapping("/{ticketId}/conversations")
    public List<CrmTicketConversation> getConversations(@PathVariable Integer ticketId) {
        return conversationService.getMessagesByTicket(ticketId);
    }

    // Tambah pesan/balasan baru ke tiket
    @PostMapping("/{ticketId}/conversations")
    public CrmTicketConversation addMessage(@PathVariable Integer ticketId, @RequestBody CrmTicketConversation conversation) {
        // Kita abaikan dulu multipart file di sini agar Om fokus ke flow datanya, 
        // tapi secara struktur Entity sudah siap menampung binary data.
        return conversationService.saveMessage(conversation);
    }
}
