package com.erp.system.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "sales_team", schema = "schema_crm")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SalesTeam {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "team_id")
    private Integer teamId;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(name = "team_leader_id")
    private Integer teamLeaderId;

    // --- FIELD BARU ---
    @Column(length = 100)
    private String region;

    @Column(name = "team_type", length = 50)
    private String teamType;

    @Column(name = "monthly_target", precision = 15, scale = 2, columnDefinition = "numeric(15,2) default 0.00")
    private BigDecimal monthlyTarget = BigDecimal.ZERO;

    @Column(name = "commission_rate", precision = 5, scale = 2, columnDefinition = "numeric(5,2) default 0.00")
    private BigDecimal commissionRate = BigDecimal.ZERO;

    @Column(name = "is_active", columnDefinition = "boolean default true")
    private Boolean isActive = true;

    @Column(length = 255)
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