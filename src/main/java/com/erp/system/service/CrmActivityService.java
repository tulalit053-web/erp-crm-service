package com.erp.system.service;

import com.erp.system.entity.CrmActivity;
import com.erp.system.repository.CrmActivityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.ArrayList;
import java.util.HashMap;

@Service
public class CrmActivityService {

    @Autowired
    private CrmActivityRepository repository;

    public List<CrmActivity> getAllActivities() {
        return repository.findAll();
    }

    public List<CrmActivity> getActivitiesByLead(Integer leadId) {
        return repository.findByLead_LeadId(leadId);
    }

    public CrmActivity createActivity(CrmActivity activity) {
        return repository.save(activity);
    }

    // Fungsi khusus untuk menandai aktivitas telah selesai
    public CrmActivity markAsDone(Integer activityId) {
        Optional<CrmActivity> optionalActivity = repository.findById(activityId);
        if (optionalActivity.isPresent()) {
            CrmActivity activity = optionalActivity.get();
            activity.setIsDone(true);
            activity.setDoneDate(LocalDateTime.now()); // Catat waktu saat ini
            return repository.save(activity);
        }
        return null; // Atau bisa lempar Exception (Data tidak ditemukan)
    }
    
    public List<CrmActivity> getAllForCalendar() {
        // Kita ambil semua agar di kalender terlihat mana yang sudah selesai dan mana yang belum
        return repository.findAll();
    }
    
 // Tambahkan method ini
    public List<CrmActivity> getPendingByUserId(Integer userId) {
        return repository.findByIsDoneFalseAndUser_UserId(userId);
    }

    public List<CrmActivity> getPendingActivities() {
        return repository.findByIsDoneFalse();
    }
    
   
}