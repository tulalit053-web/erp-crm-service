package com.erp.system.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "crm_lead_source")
public class CrmLeadSource {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "lead_source_id")
    private Integer leadSourceId;

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    // --- Constructor Kosong (Wajib untuk JPA) ---
    public CrmLeadSource() {
    }

    // --- Getters and Setters ---
    public Integer getLeadSourceId() {
        return leadSourceId;
    }

    public void setLeadSourceId(Integer leadSourceId) {
        this.leadSourceId = leadSourceId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}