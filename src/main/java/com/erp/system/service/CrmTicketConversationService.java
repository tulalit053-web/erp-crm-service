package com.erp.system.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.erp.system.entity.CrmTicketConversation;
import com.erp.system.repository.CrmTicketConversationRepository;

import java.util.List;

@Service
public class CrmTicketConversationService {

    @Autowired
    private CrmTicketConversationRepository conversationRepository;

    public List<CrmTicketConversation> getMessagesByTicket(Integer ticketId) {
        return conversationRepository.findByTicket_TicketIdOrderByCreatedAtAsc(ticketId);
    }

    @Transactional
    public CrmTicketConversation saveMessage(CrmTicketConversation conversation) {
        // Set waktu kirim saat ini
        conversation.setCreatedAt(java.time.LocalDateTime.now());
        return conversationRepository.save(conversation);
    }
}