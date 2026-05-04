package com.erp.system.repository;

import com.erp.system.entity.IrAttachment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IrAttachmentRepository extends JpaRepository<IrAttachment, Integer> {
    
    // Fungsi khusus: Cari semua attachment berdasarkan nama tabel dan ID record-nya
    List<IrAttachment> findByResModelAndResId(String resModel, Integer resId);
}