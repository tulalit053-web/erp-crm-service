package com.erp.system.controller;

import com.erp.system.entity.UtmMedium;
import com.erp.system.service.UtmMediumService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/utm-mediums")
public class UtmMediumController {

    @Autowired
    private UtmMediumService service;

    @GetMapping
    public List<UtmMedium> getAll() {
        return service.getAllMediums();
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<UtmMedium> getByName(@PathVariable String name) {
        Optional<UtmMedium> medium = service.getMediumByName(name.toLowerCase());
        return medium.map(ResponseEntity::ok)
                     .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public UtmMedium create(@RequestBody UtmMedium medium) {
        return service.createMedium(medium);
    }
    
    @PutMapping("/{id}")
    public UtmMedium update(@PathVariable Integer id, @RequestBody UtmMedium utmMedium) {
        return service.update(id, utmMedium);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) { service.delete(id); }
}