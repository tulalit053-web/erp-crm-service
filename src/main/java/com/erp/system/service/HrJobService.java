package com.erp.system.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.erp.system.entity.HrJob;
import com.erp.system.repository.HrJobRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HrJobService {

    private final HrJobRepository jobRepository;

    public List<HrJob> findAll() {
        return jobRepository.findAll();
    }

    public HrJob findById(Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found"));
    }

    public HrJob save(HrJob job) {
        return jobRepository.save(job);
    }

    public void delete(Long id) {
        jobRepository.deleteById(id);
    }
}