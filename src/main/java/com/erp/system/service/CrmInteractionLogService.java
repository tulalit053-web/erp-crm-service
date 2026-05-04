package com.erp.system.service;

import com.erp.system.entity.CrmActivity;
import com.erp.system.entity.CrmInteractionLog;
import com.erp.system.repository.CrmActivityRepository;
import com.erp.system.repository.CrmInteractionLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CrmInteractionLogService {

    @Autowired
    private CrmInteractionLogRepository logRepository;
    
    @Autowired
    private CrmActivityRepository activityRepository;

    // Mengambil semua riwayat interaksi berdasarkan ID Lead (Prospek)
    // Hasilnya sudah urut dari yang paling baru (karena logic di Repository)
    public List<CrmInteractionLog> getByLeadId(Integer leadId) {
        return logRepository.findByLead_LeadIdOrderByInteractionDateDesc(leadId);
    }

    @Transactional
    public CrmInteractionLog save(CrmInteractionLog log) {
        // Om bisa tambahkan logic di sini, misal:
        // Set tanggal otomatis jika dari frontend dikirim null
        if (log.getInteractionDate() == null) {
            log.setInteractionDate(java.time.LocalDateTime.now());
        }
        return logRepository.save(log);
    }

    @Transactional
    public void delete(Integer logId) {
        if (!logRepository.existsById(logId)) {
            throw new RuntimeException("Log ID " + logId + " tidak ditemukan");
        }
        logRepository.deleteById(logId);
    }
    
    @Transactional
    public CrmInteractionLog saveLogAndCloseActivity(CrmInteractionLog log) {
        // 1. Simpan Log Interaksi
        CrmInteractionLog savedLog = logRepository.save(log);

        // 2. Logika Auto-Close: Cari tugas yang belum selesai untuk lead ini
        if (log.getLead() != null) {
            Integer leadId = log.getLead().getLeadId();
            
            // Cari aktivitas yang statusnya is_done = false untuk lead ini
            // Kita ambil yang paling mendekati deadline
            List<CrmActivity> pendingTasks = activityRepository.findByLeadLeadIdAndIsDoneFalseOrderByDateDeadlineAsc(leadId);

            if (!pendingTasks.isEmpty()) {
                for (CrmActivity task : pendingTasks) {
                    // Opsional: Cek apakah tipe aktivitasnya cocok (misal WA log menutup WA task)
                    // Jika mau pukul rata semua task lead ini selesai, hapus pengecekan tipe
                    task.setIsDone(true);
                    task.setNote("Otomatis selesai via Interaction Log");
                    activityRepository.save(task);
                }
            }
        }
        return savedLog;
    }
    
    
}
