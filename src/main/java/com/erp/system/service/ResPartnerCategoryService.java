package com.erp.system.service;

import com.erp.system.entity.ResPartnerCategory;
import com.erp.system.repository.ResPartnerCategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ResPartnerCategoryService {

    @Autowired
    private ResPartnerCategoryRepository categoryRepository;

    // Mengambil semua data kategori/segmentasi untuk dropdown
    public List<ResPartnerCategory> getAll() {
        return categoryRepository.findAll();
    }

    // Mencari satu kategori berdasarkan ID
    public ResPartnerCategory findById(Integer id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category ID " + id + " tidak ditemukan"));
    }

    @Transactional
    public ResPartnerCategory save(ResPartnerCategory category) {
        return categoryRepository.save(category);
    }

    @Transactional
    public void delete(Integer id) {
        if (!categoryRepository.existsById(id)) {
            throw new RuntimeException("Gagal menghapus, Category ID " + id + " tidak terdaftar");
        }
        categoryRepository.deleteById(id);
    }
}
