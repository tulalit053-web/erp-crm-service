package com.erp.system.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.erp.system.entity.CrmTicket;

import java.util.List;

@Repository
public interface CrmTicketRepository extends JpaRepository<CrmTicket, Integer> {
    List<CrmTicket> findByStatus(String status);
}
