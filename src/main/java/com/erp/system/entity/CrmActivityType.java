package com.erp.system.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "crm_activity_type", schema = "schema_crm") // Eksplisit menunjuk ke schema_crm
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CrmActivityType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Sesuai dengan tipe data serial4
    @Column(name = "activity_type_id")
    private Integer activityTypeId;

    @Column(name = "name", nullable = false, length = 50)
    private String name;

    @Column(name = "icon", length = 50)
    private String icon;

    // Otomatis bernilai true jika tidak diisi, sesuai DEFAULT true di DB
    @Column(name = "is_active", columnDefinition = "boolean default true")
    private Boolean isActive = true; 
}