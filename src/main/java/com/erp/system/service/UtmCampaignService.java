package com.erp.system.service;

import com.erp.system.entity.UtmCampaign;
import com.erp.system.repository.UtmCampaignRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class UtmCampaignService {

    @Autowired
    private UtmCampaignRepository repository;

    public List<UtmCampaign> getAll() { return repository.findAll(); }

    public UtmCampaign create(UtmCampaign campaign) {
        if (campaign.getIsActive() == null) campaign.setIsActive(true);
        if (campaign.getBudget() == null) campaign.setBudget(BigDecimal.ZERO);
        if (campaign.getExpectedRevenue() == null) campaign.setExpectedRevenue(BigDecimal.ZERO);
        return repository.save(campaign);
    }

    public UtmCampaign update(Integer id, UtmCampaign details) {
        UtmCampaign existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("UTM Campaign tidak ditemukan: " + id));
        
        existing.setName(details.getName());
        existing.setStartDate(details.getStartDate());
        existing.setEndDate(details.getEndDate());
        existing.setBudget(details.getBudget() != null ? details.getBudget() : BigDecimal.ZERO);
        existing.setExpectedRevenue(details.getExpectedRevenue() != null ? details.getExpectedRevenue() : BigDecimal.ZERO);
        existing.setDescription(details.getDescription());
        existing.setIsActive(details.getIsActive());
        
        return repository.save(existing);
    }

    public void delete(Integer id) { repository.deleteById(id); }
}