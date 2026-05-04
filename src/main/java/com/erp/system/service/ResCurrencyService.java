package com.erp.system.service;

import com.erp.system.entity.ResCurrency;
import com.erp.system.repository.ResCurrencyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ResCurrencyService {

    @Autowired
    private ResCurrencyRepository repository;

    public List<ResCurrency> getAllCurrencies() {
        return repository.findAll();
    }

    // Fungsi untuk mencari mata uang spesifik berdasarkan kode namanya
    public Optional<ResCurrency> getCurrencyByName(String name) {
        return repository.findByName(name);
    }

    public ResCurrency createCurrency(ResCurrency currency) {
        return repository.save(currency);
    }
    
    // --- FUNGSI UPDATE ---
    public ResCurrency updateCurrency(Integer id, ResCurrency currencyDetails) {
        ResCurrency existingCurrency = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mata uang tidak ditemukan dengan ID: " + id));
        
        existingCurrency.setName(currencyDetails.getName());
        existingCurrency.setSymbol(currencyDetails.getSymbol());
        existingCurrency.setDescription(currencyDetails.getDescription());
        existingCurrency.setIsActive(currencyDetails.getIsActive());
        
        return repository.save(existingCurrency);
    }

    // --- FUNGSI DELETE ---
    public void deleteCurrency(Integer id) {
        repository.deleteById(id);
    }
}