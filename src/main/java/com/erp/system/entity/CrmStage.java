package com.erp.system.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "crm_stage", schema = "schema_crm")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CrmStage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "stage_id")
    private Integer stageId;

    @Column(name = "name", nullable = false, length = 50)
    private String name;

    @Column(name = "sequence")
    private Integer sequence;

    @Column(name = "is_won", columnDefinition = "boolean default false")
    private Boolean isWon = false;

    @Column(name = "is_active", columnDefinition = "boolean default true")
    private Boolean isActive = true;
}