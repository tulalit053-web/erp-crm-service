package com.erp.system.controller;

import com.erp.system.entity.SalesTeam;
import com.erp.system.service.SalesTeamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sales-teams")
public class SalesTeamController {

    @Autowired
    private SalesTeamService service;

    @GetMapping
    public List<SalesTeam> getAll() { return service.getAll(); }

    @PostMapping
    public SalesTeam create(@RequestBody SalesTeam salesTeam) { return service.create(salesTeam); }

    @PutMapping("/{id}")
    public SalesTeam update(@PathVariable Integer id, @RequestBody SalesTeam salesTeam) {
        return service.update(id, salesTeam);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) { service.delete(id); }

}