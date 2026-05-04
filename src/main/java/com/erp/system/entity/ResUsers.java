package com.erp.system.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "res_users", schema = "schema_crm")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResUsers {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long userId;

    @Column(name = "username", nullable = false, unique = true, length = 50)
    private String username;

    @Column(name = "password", nullable = false)
    private String password;

    @OneToOne
    @JoinColumn(name = "employee_id")
    private HrEmployee employee;

    @Column(name = "is_active")
    private Boolean isActive = true;
}