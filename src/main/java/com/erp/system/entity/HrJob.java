package com.erp.system.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "hr_job", schema = "schema_crm")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HrJob {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "job_id")
    private Long jobId;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "description")
    private String description;
}