package com.erp.system.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.erp.system.entity.ResUsers;

import java.util.List;
import java.util.Optional;

public interface ResUsersRepository extends JpaRepository<ResUsers, Long> {

    Optional<ResUsers> findByUsername(String username);
    

        // Filter hanya user yang merupakan sales (is_sales=true di tabel hr_employee)
        @Query("SELECT u FROM ResUsers u JOIN u.employee e WHERE e.isSales = true AND u.isActive = true")
        List<ResUsers> findActiveSalesUsers();
}
