package com.erp.system.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "res_currency", schema = "schema_crm")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResCurrency {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "currency_id")
    private Integer currencyId;

    // Memastikan Java mengenali bahwa kolom ini unik
    @Column(name = "name", nullable = false, length = 10, unique = true)
    private String name;

    @Column(name = "symbol", length = 10)
    private String symbol;

    @Column(name = "is_active", columnDefinition = "boolean default true")
    private Boolean isActive = true;

    // --- FIELD TAMBAHAN ---
    @Column(name = "description", length = 50)
    private String description;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}