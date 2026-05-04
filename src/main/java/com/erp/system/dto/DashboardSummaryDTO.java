package com.erp.system.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DashboardSummaryDTO {
    private Long pendingTasksTotal;
    private Long pendingTasksToday; // Untuk mentrigger warna merah di UI
    private Long totalActiveLeads;
    private BigDecimal expectedRevenue;
}