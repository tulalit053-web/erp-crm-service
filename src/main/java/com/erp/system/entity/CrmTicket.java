package com.erp.system.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "crm_tickets", schema = "schema_crm")
public class CrmTicket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer ticketId;

    @Column(unique = true)
    private String ticketNumber;
    private String subject;
    private String description;
    private String status = "NEW";
    private String priority = "MEDIUM";

    @ManyToOne
    @JoinColumn(name = "partner_id")
    private ResPartner partner;

    @ManyToOne
    @JoinColumn(name = "assigned_to")
    private ResUsers assignedTo;

    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();
}
