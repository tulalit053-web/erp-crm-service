package com.erp.system.service;

import com.erp.system.entity.CrmCompetitor;
import com.erp.system.repository.CrmCompetitorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CrmCompetitorService {

    @Autowired
    private CrmCompetitorRepository repository;

    public List<CrmCompetitor> getAllCompetitors() {
        return repository.findAll();
    }

    public CrmCompetitor createCompetitor(CrmCompetitor competitor) {
        return repository.save(competitor);
    }
}