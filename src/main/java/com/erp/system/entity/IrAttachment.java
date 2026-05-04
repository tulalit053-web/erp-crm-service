package com.erp.system.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "ir_attachment", schema = "schema_crm")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class IrAttachment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "attachment_id")
    private Integer attachmentId;

    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @Column(name = "file_path", nullable = false, columnDefinition = "text")
    private String filePath;

    @Column(name = "file_type", length = 50)
    private String fileType; // Contoh: "application/pdf", "image/png"

    @Column(name = "res_model", nullable = false, length = 50)
    private String resModel; // Contoh: "crm_lead" atau "res_partner"

    @Column(name = "res_id", nullable = false)
    private Integer resId; // Contoh: 1 (ID dari tabel crm_lead)

    // --- FIELD TAMBAHAN ---
    @Column(name = "file_size")
    private Long fileSize; // Menggunakan Long karena ukuran file byte bisa sangat besar

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}