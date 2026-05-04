package com.erp.system.controller;

import com.erp.system.entity.CrmActivity;
import com.erp.system.service.CrmActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/activities")
public class CrmActivityController {

    @Autowired
    private CrmActivityService service;

    @GetMapping
    public List<CrmActivity> getAll() {
        return service.getAllActivities();
    }

    // --- REVISI 1: HANYA BOLEH ADA SATU @GetMapping("/pending") ---
    @GetMapping("/pending")
    public List<CrmActivity> getPending(@RequestParam(required = false) Integer userId) {
        if (userId != null) {
            return service.getPendingByUserId(userId);
        }
        return service.getPendingActivities();
    }

    @GetMapping("/lead/{leadId}")
    public List<CrmActivity> getByLead(@PathVariable Integer leadId) {
        return service.getActivitiesByLead(leadId);
    }

    @PostMapping
    public CrmActivity create(@RequestBody CrmActivity activity) {
        return service.createActivity(activity);
    }

    @PatchMapping("/{activityId}/done")
    public ResponseEntity<CrmActivity> markAsDone(@PathVariable Integer activityId) {
        CrmActivity updatedActivity = service.markAsDone(activityId);
        if (updatedActivity != null) {
            return ResponseEntity.ok(updatedActivity);
        }
        return ResponseEntity.notFound().build();
    }
    
    // --- REVISI 2: TAMBAHKAN FILTER USER DI CALENDAR AGAR SINKRON ---
    @GetMapping("/calendar")
    public ResponseEntity<List<Map<String, Object>>> getActivitiesForCalendar(@RequestParam(required = false) Integer userId) {
        List<CrmActivity> activities;
        
        if (userId != null) {
            // Ambil aktivitas pending milik user tertentu untuk kalender
            activities = service.getPendingByUserId(userId);
        } else {
            activities = service.getAllActivities();
        }

        List<Map<String, Object>> events = new ArrayList<>();

        for (CrmActivity act : activities) {
            Map<String, Object> event = new HashMap<>();
            event.put("id", act.getActivityId());
            
            String title = "[" + act.getActivityType().getName() + "] " + act.getSummary();
            event.put("title", title);
            event.put("start", act.getDateDeadline()); 
            
            // Logika warna
            if (act.getIsDone()) {
                event.put("backgroundColor", "#10b981"); // emerald-500
                event.put("borderColor", "#059669");
            } else if (act.getDateDeadline().isBefore(LocalDate.now())) {
                event.put("backgroundColor", "#ef4444"); // red-500
                event.put("borderColor", "#dc2626");
            } else {
                event.put("backgroundColor", "#6366f1"); // indigo-500
                event.put("borderColor", "#4f46e5");
            }
            
            Map<String, Object> extras = new HashMap<>();
            extras.put("leadName", act.getLead() != null ? act.getLead().getName() : "Internal");
            extras.put("status", act.getIsDone() ? "Selesai" : "Pending");
            event.put("extendedProps", extras);

            events.add(event);
        }
        
        return ResponseEntity.ok(events);
    }
}