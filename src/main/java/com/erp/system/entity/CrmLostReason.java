package com.erp.system.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "crm_lost_reason", schema = "schema_crm")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CrmLostReason {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "lost_reason_id")
    private Integer lostReasonId;

    @Column(name = "name", nullable = false, length = 100)
    private String name; // Contoh: "Harga Terlalu Mahal"

    @Column(name = "is_active", columnDefinition = "boolean default true")
    private Boolean isActive = true;

    // --- FIELD TAMBAHAN ---
    @Column(name = "description", length = 255)
    private String description;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}