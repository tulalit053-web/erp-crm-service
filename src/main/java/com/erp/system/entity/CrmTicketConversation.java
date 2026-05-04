package com.erp.system.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.sql.Types;
import java.time.LocalDateTime;

import org.hibernate.annotations.JdbcTypeCode;

@Data
@Entity
@Table(name = "crm_ticket_conversations", schema = "schema_crm")
public class CrmTicketConversation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer conversationId;

    @ManyToOne
    @JoinColumn(name = "ticket_id", nullable = false)
    private CrmTicket ticket;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private ResUsers user;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String message;

    private String attachmentName;

    @Lob
    @Column(name = "attachment_data")
    @JdbcTypeCode(Types.BINARY)
    private byte[] attachmentData;

    private LocalDateTime createdAt = LocalDateTime.now();
}