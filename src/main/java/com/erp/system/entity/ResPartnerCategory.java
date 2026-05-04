package com.erp.system.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "res_partner_category", schema = "schema_crm")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ResPartnerCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "category_id")
    private Integer categoryId;

    @Column(name = "name", nullable = false, length = 50)
    private String name;

    @Column(name = "color_code", length = 10)
    private String colorCode;
}