package com.erp.system.controller;

import com.erp.system.entity.ResPartnerCategory;
import com.erp.system.service.ResPartnerCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/partner-categories")
@CrossOrigin(origins = "http://localhost:4200")
public class ResPartnerCategoryController {

    @Autowired
    private ResPartnerCategoryService categoryService;

    // URL: GET http://localhost:8081/api/partner-categories
    @GetMapping
    public ResponseEntity<List<ResPartnerCategory>> getAll() {
        return ResponseEntity.ok(categoryService.getAll());
    }

    // URL: GET http://localhost:8081/api/partner-categories/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ResPartnerCategory> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(categoryService.findById(id));
    }

    // URL: POST http://localhost:8081/api/partner-categories
    @PostMapping
    public ResponseEntity<ResPartnerCategory> create(@RequestBody ResPartnerCategory category) {
        return ResponseEntity.ok(categoryService.save(category));
    }

    // URL: PUT http://localhost:8081/api/partner-categories/{id}
    @PutMapping("/{id}")
    public ResponseEntity<ResPartnerCategory> update(@PathVariable Integer id, @RequestBody ResPartnerCategory details) {
        ResPartnerCategory existing = categoryService.findById(id);
        
        existing.setName(details.getName());
        existing.setColorCode(details.getColorCode()); // Untuk label warna di UI
        
        return ResponseEntity.ok(categoryService.save(existing));
    }

    // URL: DELETE http://localhost:8081/api/partner-categories/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        categoryService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
