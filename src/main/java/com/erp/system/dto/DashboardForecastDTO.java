package com.erp.system.dto;

import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Builder
public class DashboardForecastDTO {
    private BigDecimal monthlyTarget;    // Target bulan ini (Rp)
    private BigDecimal actualRevenue;     // Lead yang sudah WON (Rp)
    private BigDecimal weightedForecast;  // (Lead Aktif * Probability) (Rp)
    private Double targetAchievement;     // Persentase Target vs Actual (%)
    private Double closingRate;           // Persentase Closing (%)
}
