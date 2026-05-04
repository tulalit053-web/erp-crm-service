package com.erp.system.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.erp.system.entity.CrmTicket;
import com.erp.system.repository.CrmTicketRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CrmTicketService {

    @Autowired
    private CrmTicketRepository ticketRepository;

    public List<CrmTicket> getAllTickets() {
        return ticketRepository.findAll();
    }

    @Transactional
    public CrmTicket createTicket(CrmTicket ticket) {
        // Logika Ticket Number: TKT + YearMonthDay + JamMenitDetik
        String timestamp = LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
        ticket.setTicketNumber("TKT-" + timestamp);
        ticket.setCreatedAt(LocalDateTime.now());
        ticket.setUpdatedAt(LocalDateTime.now());
        return ticketRepository.save(ticket);
    }

    @Transactional
    public CrmTicket updateTicketStatus(Integer id, String newStatus) {
        CrmTicket ticket = ticketRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Tiket tidak ditemukan"));
        ticket.setStatus(newStatus);
        ticket.setUpdatedAt(LocalDateTime.now());
        return ticketRepository.save(ticket);
    }
}