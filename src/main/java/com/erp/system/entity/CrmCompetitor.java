package com.erp.system.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "crm_competitor", schema = "schema_crm")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CrmCompetitor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "competitor_id")
    private Integer competitorId;

    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Column(name = "strength", columnDefinition = "text")
    private String strength;

    @Column(name = "weakness", columnDefinition = "text")
    private String weakness;

    @Column(name = "is_active", columnDefinition = "boolean default true")
    private Boolean isActive = true;

    // --- FIELD TAMBAHAN ---
    @Column(name = "website", length = 255)
    private String website;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}