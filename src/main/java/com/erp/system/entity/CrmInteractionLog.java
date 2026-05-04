package com.erp.system.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "crm_interaction_log", schema = "schema_crm")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CrmInteractionLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "log_id")
    private Integer logId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lead_id")
    @JsonBackReference
    private CrmLead lead;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private ResUsers user;

    @Column(name = "interaction_type", length = 50)
    private String interactionType;

    @Column(name = "note", columnDefinition = "TEXT")
    private String note;

    @Column(name = "interaction_date")
    private LocalDateTime interactionDate = LocalDateTime.now();
    
    @Lob
    @Column(name = "attachment_data")
    private byte[] attachmentData; // Menyimpan isi file dalam bentuk binary

    @Column(name = "attachment_name")
    private String attachmentName;
}