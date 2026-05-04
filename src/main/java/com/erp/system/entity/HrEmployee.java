package com.erp.system.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "hr_employee", schema = "schema_crm")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HrEmployee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "employee_id")
    private Long employeeId;

    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Column(name = "email", unique = true, length = 100)
    private String email;

    @Column(name = "phone", length = 20)
    private String phone;

    @ManyToOne
    @JoinColumn(name = "job_id")
    private HrJob job;

    @Column(name = "is_sales")
    private Boolean isSales = true;
}