package com.erp.system.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "res_partner", schema = "schema_crm")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResPartner {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "partner_id")
    private Integer partnerId;

    @Column(name = "company_type", length = 20, columnDefinition = "varchar(20) default 'company'")
    private String companyType = "company";

    @Column(name = "parent_id")
    private Integer parentId;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(name = "job_title", length = 100)
    private String jobTitle;

    @Column(length = 100)
    private String email;

    @Column(length = 50)
    private String phone;

    @Column(length = 50)
    private String mobile;

    @Column(length = 150)
    private String website;

    @Column(name = "tax_id", length = 50)
    private String taxId;

    @Column(columnDefinition = "text")
    private String address;

    @Column(name = "is_customer", columnDefinition = "boolean default false")
    private Boolean isCustomer = false;

    @Column(name = "is_supplier", columnDefinition = "boolean default false")
    private Boolean isSupplier = false;

    @Column(name = "is_active", columnDefinition = "boolean default true")
    private Boolean isActive = true;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "category_id")
    private ResPartnerCategory category;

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