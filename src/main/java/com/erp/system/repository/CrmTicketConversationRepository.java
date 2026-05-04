package com.erp.system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.erp.system.entity.CrmTicketConversation;

import java.util.List;

@Repository
public interface CrmTicketConversationRepository extends JpaRepository<CrmTicketConversation, Integer> {
    // Cari semua chat di satu tiket, urutkan berdasarkan waktu buat
    List<CrmTicketConversation> findByTicket_TicketIdOrderByCreatedAtAsc(Integer ticketId);
}
