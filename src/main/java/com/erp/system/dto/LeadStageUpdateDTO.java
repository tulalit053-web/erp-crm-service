package com.erp.system.dto;


public class LeadStageUpdateDTO {

    
    private Integer stageId;
    private String description; // Tambahan untuk menampung alasan pindah stage

    public Integer getStageId() { return stageId; }
    public void setStageId(Integer stageId) { this.stageId = stageId; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}

