package com.erp.system.dto;

import lombok.Data;

@Data
public class EmailRequest {
    private Long leadId;
    private Long userId; // Sales yang mengirim
    private String to;
    private String subject;
    private String body;
}
