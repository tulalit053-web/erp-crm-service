package com.erp.system.repository;



import jakarta.persistence.Column;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.erp.system.entity.CrmActivity;

import java.time.LocalTime;
import java.util.List;

@Repository
public interface CrmActivityRepository extends JpaRepository<CrmActivity, Integer> {
	
	Long countByIsDoneFalse();
    Long countByIsDoneFalseAndDateDeadline(java.time.LocalDate date);
     
    // Tarik semua aktivitas untuk sebuah Lead (Prospek) tertentu
    List<CrmActivity> findByLead_LeadId(Integer leadId);
 
    List<CrmActivity> findByLeadLeadIdAndIsDoneFalseOrderByDateDeadlineAsc(Integer leadId);
    
 // Query otomatis Spring Data JPA: cari yg belum selesai berdasarkan ID User
    List<CrmActivity> findByIsDoneFalseAndUser_UserId(Integer userId);
    
    // Query untuk semua yang belum selesai (untuk filter "Semua Tim")
    List<CrmActivity> findByIsDoneFalse();
    
}