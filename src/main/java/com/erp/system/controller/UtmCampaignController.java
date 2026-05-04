package com.erp.system.controller;

import com.erp.system.entity.UtmCampaign;
import com.erp.system.service.UtmCampaignService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/campaigns")
public class UtmCampaignController {

    @Autowired
    private UtmCampaignService service;

    @GetMapping
    public List<UtmCampaign> getAll() { return service.getAll(); }

    @PostMapping
    public UtmCampaign create(@RequestBody UtmCampaign campaign) { return service.create(campaign); }

    @PutMapping("/{id}")
    public UtmCampaign update(@PathVariable Integer id, @RequestBody UtmCampaign campaign) {
        return service.update(id, campaign);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) { service.delete(id); }
}