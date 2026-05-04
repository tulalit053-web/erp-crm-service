package com.erp.system.controller;

import com.erp.system.entity.UtmSource;
import com.erp.system.service.UtmSourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/utm-sources")
public class UtmSourceController {

    @Autowired
    private UtmSourceService service;

    @GetMapping
    public List<UtmSource> getAll() {
        return service.getAllSources();
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<UtmSource> getByName(@PathVariable String name) {
        Optional<UtmSource> source = service.getSourceByName(name.toLowerCase());
        return source.map(ResponseEntity::ok)
                     .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public UtmSource create(@RequestBody UtmSource source) {
        return service.createSource(source);
    }
    
    @PutMapping("/{id}")
    public UtmSource update(@PathVariable Integer id, @RequestBody UtmSource utmSource) {
        return service.update(id, utmSource);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) { service.delete(id); }
}