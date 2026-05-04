package com.erp.system.service;

import com.erp.system.entity.IrAttachment;
import com.erp.system.repository.IrAttachmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IrAttachmentService {

    @Autowired
    private IrAttachmentRepository repository;

    // Menampilkan semua attachment (Mungkin jarang dipakai untuk sistem besar)
    public List<IrAttachment> getAllAttachments() {
        return repository.findAll();
    }

    // Menampilkan attachment untuk dokumen/record tertentu saja
    public List<IrAttachment> getAttachmentsForRecord(String resModel, Integer resId) {
        return repository.findByResModelAndResId(resModel, resId);
    }

    // Menyimpan metadata attachment ke database
    public IrAttachment saveAttachmentData(IrAttachment attachment) {
        return repository.save(attachment);
    }
}