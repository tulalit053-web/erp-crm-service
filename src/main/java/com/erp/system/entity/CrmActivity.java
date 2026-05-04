package com.erp.system.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;


@Entity
@Table(name = "crm_activity", schema = "schema_crm")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CrmActivity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "activity_id")
    private Integer activityId;

    // --- RELASI KE TABEL LAIN ---
    // Tambahkan JsonIgnoreProperties untuk mencegah error infinite loop saat serialisasi JSON
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "lead_id", nullable = true) // Set nullable true jika tugas internal
    @JsonIgnoreProperties({"activities", "stage"}) // Hindari memuat data rekursif dari Lead
    private CrmLead lead;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "activity_type_id", nullable = false) // Berikan nullable=false jika wajib 
    private CrmActivityType activityType;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id") 
    private ResUsers user;

    // --- DETAIL AKTIVITAS ---
    @Column(name = "summary", length = 200, nullable = false)
    private String summary;

    @Column(name = "note", columnDefinition = "text")
    private String note;

    @Column(name = "date_deadline", nullable = false)
    private LocalDate dateDeadline;

    // Relasi ke User (Gunakan default value agar tidak null di DB jika belum ada sistem Login)
   // @Column(name = "user_id")
    //private Integer userId = 1; 

    @Column(name = "is_done", columnDefinition = "boolean default false")
    private Boolean isDone = false;

    @Column(name = "done_date")
    private LocalDateTime doneDate;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "start_time")
    private LocalTime startTime; // Jam mulai

    @Column(name = "end_time")
    private LocalTime endTime;   // Jam selesai

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        // Pastikan isDone tidak null saat insert
        if (this.isDone == null) {
            this.isDone = false;
        }
    }
}