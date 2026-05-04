package com.erp.system.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.erp.system.entity.CrmTicket;
import com.erp.system.service.CrmTicketService;

import java.util.List;

@RestController
@RequestMapping("/api/crm/tickets")
@CrossOrigin(origins = "http://localhost:4200", allowCredentials = "true")
public class CrmTicketController {

    @Autowired
    private CrmTicketService ticketService;

    @GetMapping
    public List<CrmTicket> findAll() {
        return ticketService.getAllTickets();
    }

    @PostMapping
    public ResponseEntity<CrmTicket> save(@RequestBody CrmTicket ticket) {
        return ResponseEntity.ok(ticketService.createTicket(ticket));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<CrmTicket> patchStatus(@PathVariable Integer id, @RequestParam String status) {
        return ResponseEntity.ok(ticketService.updateTicketStatus(id, status));
    }
}