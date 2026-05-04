package com.erp.system.controller;

import com.erp.system.entity.ResPartner;
import com.erp.system.service.ResPartnerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/partners")
public class ResPartnerController {

    @Autowired
    private ResPartnerService service;

    @GetMapping
    public List<ResPartner> getAll() { return service.getAll(); }

    @PostMapping
    public ResPartner create(@RequestBody ResPartner partner) { return service.create(partner); }

    @PutMapping("/{id}")
    public ResPartner update(@PathVariable Integer id, @RequestBody ResPartner partner) {
        return service.update(id, partner);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) { service.delete(id); }
}