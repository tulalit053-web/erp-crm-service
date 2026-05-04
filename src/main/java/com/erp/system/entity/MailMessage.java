package com.erp.system.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "mail_message", schema = "schema_crm")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MailMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "message_id")
    private Integer messageId;

    // --- FITUR POLYMORPHIC (Menempel ke tabel apa saja) ---
    @Column(name = "res_model", nullable = false, length = 50)
    private String resModel; 

    @Column(name = "res_id", nullable = false)
    private Integer resId; 

    // --- FITUR RELASI (Siapa yang menulis pesan) ---
    // Mapping ForeignKey ke tabel ResPartner
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "author_id", referencedColumnName = "partner_id")
    private ResPartner author;

    // --- FIELD TAMBAHAN ---
    @Column(name = "subject", length = 255)
    private String subject;

    @Column(name = "body", nullable = false, columnDefinition = "text")
    private String body;

    @Column(name = "message_type", length = 20)
    private String messageType; // Contoh: "email", "comment", "notification"

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}