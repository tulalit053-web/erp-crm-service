package com.erp.system.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Data
@Entity
@Table(name = "sales_targets", schema = "schema_crm")
public class SalesTarget {
    
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "target_id") // Optional: biasakan pakai nama id spesifik
    private Long targetId;
    
    private String period; // Format: YYYY-MM
    
    // REVISI: Mengubah dari String ke relasi ManyToOne dengan User
    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private ResUsers salesperson; // Ini untuk Assignment spesifik ke orangnya
    
    @Column(name = "target_amount")
    private BigDecimal targetAmount;
    
    private String notes;
    
    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;
}