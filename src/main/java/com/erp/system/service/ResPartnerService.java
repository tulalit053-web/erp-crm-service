package com.erp.system.service;

import com.erp.system.entity.ResPartner;
import com.erp.system.repository.ResPartnerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResPartnerService {

    @Autowired
    private ResPartnerRepository repository;

    public List<ResPartner> getAll() { return repository.findAll(); }

    public ResPartner create(ResPartner partner) {
        if (partner.getIsCustomer() == null) partner.setIsCustomer(false);
        if (partner.getIsSupplier() == null) partner.setIsSupplier(false);
        if (partner.getIsActive() == null) partner.setIsActive(true);
        if (partner.getCompanyType() == null) partner.setCompanyType("company");
        return repository.save(partner);
    }

    public ResPartner update(Integer id, ResPartner details) {
        ResPartner existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Partner tidak ditemukan: " + id));
        
        existing.setCompanyType(details.getCompanyType());
        existing.setParentId(details.getParentId());
        existing.setName(details.getName());
        existing.setJobTitle(details.getJobTitle());
        existing.setEmail(details.getEmail());
        existing.setPhone(details.getPhone());
        existing.setMobile(details.getMobile());
        existing.setWebsite(details.getWebsite());
        existing.setTaxId(details.getTaxId());
        existing.setAddress(details.getAddress());
        existing.setIsCustomer(details.getIsCustomer());
        existing.setIsSupplier(details.getIsSupplier());
        existing.setIsActive(details.getIsActive());
        if (details.getCategory() != null) {
            existing.setCategory(details.getCategory());
        }
        
        return repository.save(existing);
    }

    public void delete(Integer id) { repository.deleteById(id); }

}