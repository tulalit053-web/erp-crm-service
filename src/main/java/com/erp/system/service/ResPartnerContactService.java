package com.erp.system.service;

import com.erp.system.entity.ResPartnerContact;
import com.erp.system.repository.ResPartnerContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ResPartnerContactService {

    @Autowired
    private ResPartnerContactRepository contactRepository;

    // Mengambil semua kontak berdasarkan ID Partner (Perusahaan)
    public List<ResPartnerContact> getByPartnerId(Integer partnerId) {
        return contactRepository.findByPartnerPartnerId(partnerId);
    }

    // Mengambil detail satu kontak berdasarkan ID Kontak
    public ResPartnerContact findById(Integer id) {
        return contactRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contact ID " + id + " tidak ditemukan"));
    }

    /*@Transactional
    public ResPartnerContact save(ResPartnerContact contact) {
        // Logika bisnis tambahan bisa ditaruh di sini (misal validasi email)
        return contactRepository.save(contact);
    }*/

    @Transactional
    public void delete(Integer id) {
        if (!contactRepository.existsById(id)) {
            throw new RuntimeException("Gagal menghapus, Contact ID " + id + " tidak ada");
        }
        contactRepository.deleteById(id);
    }
    
    @Transactional
    public ResPartnerContact save(ResPartnerContact contact) {
        // Jika kontak baru ini diset sebagai Primary
        if (contact.getIsPrimary() != null && contact.getIsPrimary()) {
            // Ambil semua kontak di perusahaan yang sama
            List<ResPartnerContact> others = contactRepository.findByPartnerPartnerId(contact.getPartner().getPartnerId());
            // Set semua jadi false dulu
            others.forEach(c -> c.setIsPrimary(false));
            contactRepository.saveAll(others);
        }
        return contactRepository.save(contact);
    }
}