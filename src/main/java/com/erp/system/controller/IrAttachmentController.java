package com.erp.system.controller;

import com.erp.system.entity.IrAttachment;
import com.erp.system.service.IrAttachmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attachments")
public class IrAttachmentController {

    @Autowired
    private IrAttachmentService service;

    @GetMapping
    public List<IrAttachment> getAll() {
        return service.getAllAttachments();
    }

    // Contoh akses: GET /api/attachments/record/crm_lead/5
    // Ini akan menampilkan semua file yang dilampirkan pada Lead dengan ID 5
    @GetMapping("/record/{resModel}/{resId}")
    public List<IrAttachment> getByRecord(
            @PathVariable String resModel, 
            @PathVariable Integer resId) {
        return service.getAttachmentsForRecord(resModel, resId);
    }

    @PostMapping
    public IrAttachment create(@RequestBody IrAttachment attachment) {
        return service.saveAttachmentData(attachment);
    }
}