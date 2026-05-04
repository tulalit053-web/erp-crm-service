package com.erp.system.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "utm_campaign", schema = "schema_crm")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UtmCampaign {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "campaign_id")
    private Integer campaignId;

    @Column(name = "name", nullable = false, length = 150, unique = true)
    private String name;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    // Default di set ke 0.00 langsung di Java agar tidak NullPointer saat perhitungan
    @Column(name = "budget", precision = 15, scale = 2, columnDefinition = "numeric(15,2) default 0.00")
    private BigDecimal budget = BigDecimal.ZERO;

    @Column(name = "expected_revenue", precision = 15, scale = 2, columnDefinition = "numeric(15,2) default 0.00")
    private BigDecimal expectedRevenue = BigDecimal.ZERO;

    @Column(name = "is_active", columnDefinition = "boolean default true")
    private Boolean isActive = true;

    // --- FIELD TAMBAHAN ---
    @Column(name = "description", columnDefinition = "text")
    private String description;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}