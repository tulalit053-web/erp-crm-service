package com.erp.system.controller;

import com.erp.system.entity.ResCurrency;
import com.erp.system.service.ResCurrencyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/currencies")
public class ResCurrencyController {

    @Autowired
    private ResCurrencyService service;

    @GetMapping
    public List<ResCurrency> getAll() {
        return service.getAllCurrencies();
    }

    // Contoh akses: GET /api/currencies/code/IDR
    @GetMapping("/code/{name}")
    public ResponseEntity<ResCurrency> getByName(@PathVariable String name) {
        Optional<ResCurrency> currency = service.getCurrencyByName(name.toUpperCase());
        return currency.map(ResponseEntity::ok)
                       .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResCurrency create(@RequestBody ResCurrency currency) {
        // Memastikan kode mata uang selalu disimpan dalam huruf besar (Uppercase)
        currency.setName(currency.getName().toUpperCase());
        return service.createCurrency(currency);
    }
    
    @PutMapping("/{id}")
    public ResCurrency update(@PathVariable Integer id, @RequestBody ResCurrency currency) {
        return service.updateCurrency(id, currency);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.deleteCurrency(id);
    }
}