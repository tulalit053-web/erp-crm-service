package com.erp.system.controller;

import com.erp.system.entity.CrmCompetitor;
import com.erp.system.service.CrmCompetitorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/competitors")
public class CrmCompetitorController {

    @Autowired
    private CrmCompetitorService service;

    @GetMapping
    public List<CrmCompetitor> getAll() {
        return service.getAllCompetitors();
    }

    @PostMapping
    public CrmCompetitor create(@RequestBody CrmCompetitor competitor) {
        return service.createCompetitor(competitor);
    }
}