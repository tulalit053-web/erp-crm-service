package com.erp.system.service;

import com.erp.system.dto.DashboardForecastDTO;
import com.erp.system.dto.DashboardSummaryDTO;
import com.erp.system.entity.CrmActivity;
import com.erp.system.entity.CrmLead;
import com.erp.system.entity.CrmMonthlyTarget;
import com.erp.system.repository.CrmActivityRepository;
import com.erp.system.repository.CrmLeadRepository;
import com.erp.system.repository.CrmMonthlyTargetRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    @Autowired
    private CrmActivityRepository activityRepository;

    @Autowired
    private CrmLeadRepository leadRepository;
    
    @Autowired
    private CrmMonthlyTargetRepository targetRepository;

    public DashboardSummaryDTO getDashboardSummary() {
        DashboardSummaryDTO summary = new DashboardSummaryDTO();

        // Mengisi Data Card 1
        summary.setPendingTasksTotal(activityRepository.countByIsDoneFalse());
        summary.setPendingTasksToday(activityRepository.countByIsDoneFalseAndDateDeadline(LocalDate.now()));

        // Mengisi Data Card 2 & 3
        summary.setTotalActiveLeads(leadRepository.countActiveLeads());
        summary.setExpectedRevenue(leadRepository.sumExpectedRevenueForActiveLeads());

        return summary;
    }
    
    public List<CrmActivity> getPendingActivities() {
        // Mengambil semua aktivitas yang is_done = false
        return activityRepository.findByIsDoneFalse();
    }
    
    public DashboardForecastDTO getForecastingData(Integer userId, int month, int year) {
        // 1. Ambil Target (Navigasi ke salesperson.userId)
    	BigDecimal target = targetRepository.findBySalesperson_UserIdAndTargetMonthAndTargetYear(userId, month, year)
    	        .map(CrmMonthlyTarget::getTargetAmount)
    	        .orElse(BigDecimal.ZERO);

        // 2. Ambil semua data lead sekaligus (biar gak hit database berkali-kali)
        List<CrmLead> allLeads = leadRepository.findAll();

        // 3. Hitung Actual Revenue (Lead stage 'WON' milik user tersebut)
        List<CrmLead> wonLeads = allLeads.stream()
                .filter(l -> l.getSalesperson() != null && l.getSalesperson().getUserId().equals(userId))
                .filter(l -> l.getStage() != null && "WON".equalsIgnoreCase(l.getStage().getName()))
                .collect(Collectors.toList());

        BigDecimal actual = wonLeads.stream()
                .map(l -> l.getExpectedRevenue() != null ? l.getExpectedRevenue() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 4. Hitung Weighted Forecast (Hanya untuk Lead AKTIF & Belum Closing)
        double weighted = allLeads.stream()
                .filter(l -> l.getSalesperson() != null && l.getSalesperson().getUserId().equals(userId))
                .filter(l -> l.getIsActive() != null && l.getIsActive())
                .filter(l -> l.getStage() != null && 
                        !"WON".equalsIgnoreCase(l.getStage().getName()) && 
                        !"LOST".equalsIgnoreCase(l.getStage().getName()))
                .mapToDouble(l -> {
                    BigDecimal revenue = l.getExpectedRevenue() != null ? l.getExpectedRevenue() : BigDecimal.ZERO;
                    BigDecimal prob = l.getProbability() != null ? l.getProbability() : BigDecimal.ZERO;
                    
                    // Rumus: Revenue * (Probability / 100)
                    return revenue.multiply(
                        prob.divide(new BigDecimal("100"), 4, RoundingMode.HALF_UP)
                    ).doubleValue();
                })
                .sum();

        // 5. Hitung Closing Rate (Total WON / (Total WON + Total LOST)) khusus user ini
        long totalWon = wonLeads.size();
        long totalLost = allLeads.stream()
                .filter(l -> l.getSalesperson() != null && l.getSalesperson().getUserId().equals(userId))
                .filter(l -> l.getStage() != null && "LOST".equalsIgnoreCase(l.getStage().getName()))
                .count();

        double closingRate = (totalWon + totalLost) == 0 ? 0 : (double) totalWon / (totalWon + totalLost) * 100;

        // 6. Hitung Pencapaian Target (%)
        double achievement = (target.compareTo(BigDecimal.ZERO) > 0) 
                ? (actual.doubleValue() / target.doubleValue() * 100) 
                : 0;

        return DashboardForecastDTO.builder()
                .monthlyTarget(target)
                .actualRevenue(actual)
                .weightedForecast(BigDecimal.valueOf(weighted))
                .targetAchievement(achievement)
                .closingRate(closingRate)
                .build();
    }
    
}