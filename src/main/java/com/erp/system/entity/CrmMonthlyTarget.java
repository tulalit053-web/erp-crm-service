package com.erp.system.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "crm_monthly_target", schema = "schema_crm")
@Data
public class CrmMonthlyTarget {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer targetId;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private ResUsers salesperson;

    @Column(name = "target_month", nullable = false)
    private Integer targetMonth; // 1-12

    @Column(name = "target_year", nullable = false)
    private Integer targetYear;

    @Column(name = "target_amount", precision = 15, scale = 2)
    private BigDecimal targetAmount;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}