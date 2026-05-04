package com.erp.system.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "crm_lead_history")
public class CrmLeadHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer historyId;

    // Relasi ke tabel CrmLead
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lead_id", nullable = false)
    private CrmLead lead;

    // Relasi ke tabel CrmStage (Stage Lama)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "old_stage_id")
    private CrmStage oldStage;

    // Relasi ke tabel CrmStage (Stage Baru)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "new_stage_id")
    private CrmStage newStage;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "changed_at", updatable = false)
    private LocalDateTime changedAt;

    // --- Otomatis isi tanggal saat data dibuat ---
    @PrePersist
    protected void onCreate() {
        this.changedAt = LocalDateTime.now();
    }

    // --- Constructor Kosong (Wajib JPA) ---
    public CrmLeadHistory() {}

    // --- GETTER & SETTER ---
    public Integer getHistoryId() { return historyId; }
    public void setHistoryId(Integer historyId) { this.historyId = historyId; }

    public CrmLead getLead() { return lead; }
    public void setLead(CrmLead lead) { this.lead = lead; }

    public CrmStage getOldStage() { return oldStage; }
    public void setOldStage(CrmStage oldStage) { this.oldStage = oldStage; }

    public CrmStage getNewStage() { return newStage; }
    public void setNewStage(CrmStage newStage) { this.newStage = newStage; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getChangedAt() { return changedAt; }
    public void setChangedAt(LocalDateTime changedAt) { this.changedAt = changedAt; }
}
