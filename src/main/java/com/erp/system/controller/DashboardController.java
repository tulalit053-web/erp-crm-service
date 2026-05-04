package com.erp.system.controller;

import com.erp.system.dto.DashboardForecastDTO;
import com.erp.system.dto.DashboardSummaryDTO;
import com.erp.system.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;

import com.erp.system.entity.CrmActivity;
import com.erp.system.repository.SalesTargetRepository;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;
    
    @Autowired
    private SalesTargetRepository salesTargetRepository;

    @GetMapping("/summary")
    public DashboardSummaryDTO getSummary() {
        return dashboardService.getDashboardSummary();
    }
    
    @GetMapping("/pending")
    public List<CrmActivity> getPending() {
        return dashboardService.getPendingActivities();
    }
    
    @GetMapping("/forecast")
    public ResponseEntity<DashboardForecastDTO> getForecast(
            @RequestParam Integer userId,
            @RequestParam int month,
            @RequestParam int year) {
        return ResponseEntity.ok(dashboardService.getForecastingData(userId, month, year));
    }
    
    @GetMapping("/sales-performance")
    public ResponseEntity<?> getSalesPerformance(@RequestParam Long userId, @RequestParam String period) {
        
        // 1. Ambil target dari tabel sales_targets
        BigDecimal target = salesTargetRepository.findTargetAmountByUserIdAndPeriod(userId, period);
        
        // 2. Ambil aktual dari tabel transaksi (Di-comment sementara sesuai request)
        // BigDecimal actual = salesOrderRepository.calculateTotalSalesByUserIdAndPeriod(userId, period);
        
        // Dummy value 0 untuk actual sementara fitur Sales Order belum dibuat
        BigDecimal actual = BigDecimal.ZERO; 
        
        // 3. Jika user belum punya target di bulan tersebut, hindari error bagi nol (ArithmeticException)
        if (target == null || target.compareTo(BigDecimal.ZERO) == 0) {
            return ResponseEntity.ok(Map.of(
                "target", 0,
                "actual", actual,
                "percentage", 0
            ));
        }

        // 4. Kalkulasi persentase (karena actual 0, hasil percentage saat ini pasti 0)
        BigDecimal percentage = actual.divide(target, 4, RoundingMode.HALF_UP).multiply(new BigDecimal(100));

        // Mengembalikan response JSON
        return ResponseEntity.ok(Map.of(
            "target", target,
            "actual", actual,
            "percentage", percentage
        ));
    }
    
}