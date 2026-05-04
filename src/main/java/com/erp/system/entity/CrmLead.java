package com.erp.system.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import java.util.HashSet;
import java.util.List;

@Entity
@Table(name = "crm_lead", schema = "schema_crm")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CrmLead {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "lead_id")
    private Integer leadId;

    @Column(name = "type", length = 20, columnDefinition = "varchar(20) default 'lead'")
    private String type = "lead";

    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Column(name = "contact_name", length = 100)
    private String contactName;

    @Column(name = "email_from", length = 100)
    private String emailFrom;

    @Column(name = "phone", length = 50)
    private String phone;

    // --- AREA RELASI FOREIGN KEY (MASTER DATA) ---

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "partner_id")
    private ResPartner partner;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "stage_id")
    private CrmStage stage;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "sales_team_id")
    private SalesTeam salesTeam;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "currency_id")
    private ResCurrency currency;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "campaign_id")
    private UtmCampaign campaign;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "medium_id")
    private UtmMedium medium;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "lost_reason_id")
    private CrmLostReason lostReason;

    // --- AKHIR AREA RELASI ---
    
    @Column(name = "created_by")
    private Integer createdBy;
    
    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private ResUsers salesperson; // Ini untuk Assignment spesifik ke orangnya

    @ManyToOne
    @JoinColumn(name = "lead_source_id")
    private CrmLeadSource source; //

    // Nilai Angka & Keuangan
    @Column(name = "expected_revenue", precision = 15, scale = 2, columnDefinition = "numeric(15,2) default 0.00")
    private BigDecimal expectedRevenue = BigDecimal.ZERO;

    @Column(name = "probability", precision = 5, scale = 2, columnDefinition = "numeric(5,2) default 0.00")
    private BigDecimal probability = BigDecimal.ZERO;
    
    @Column(name = "priority", columnDefinition = "int4 default 0")
    private Integer priority = 0; // 0=Low, 1=Medium, 2=High, 3=Very High

    // Tanggal
    @Column(name = "date_deadline")
    private LocalDate dateDeadline;

    @Column(name = "date_closed")
    private LocalDateTime dateClosed;

    // Teks Panjang & Status
    @Column(name = "description", columnDefinition = "text")
    private String description;

    @Column(name = "is_active", columnDefinition = "boolean default true")
    private Boolean isActive = true;

    // Audit Trail
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @Column(name = "contact_phone", length = 20)
    private String contactPhone;
    
    public String getContactPhone() { return contactPhone; }
    public void setContactPhone(String contactPhone) { this.contactPhone = contactPhone; }
    
    @OneToMany(mappedBy = "lead", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<CrmInteractionLog> interactionLogs;
    
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
    
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "lead_competitor_rel", // Nama tabel persis seperti di PostgreSQL
            schema = "schema_crm",
            joinColumns = @JoinColumn(name = "lead_id"), // ID dari tabel ini
            inverseJoinColumns = @JoinColumn(name = "competitor_id") // ID dari tabel target
    )
    private Set<CrmCompetitor> competitors = new HashSet<>();
    
    public void addInteractionLog(CrmInteractionLog log) {
        interactionLogs.add(log);
        log.setLead(this);
    }
    
}