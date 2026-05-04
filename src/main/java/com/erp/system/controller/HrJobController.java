package com.erp.system.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.erp.system.entity.HrJob;
import com.erp.system.service.HrJobService;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class HrJobController {

    private final HrJobService jobService;

    @GetMapping
    public List<HrJob> getAll() {
        return jobService.findAll();
    }

    @GetMapping("/{id}")
    public HrJob getById(@PathVariable Long id) {
        return jobService.findById(id);
    }

    @PostMapping
    public HrJob create(@RequestBody HrJob job) {
        return jobService.save(job);
    }

    @PutMapping("/{id}")
    public HrJob update(@PathVariable Long id, @RequestBody HrJob job) {
        job.setJobId(id);
        return jobService.save(job);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        jobService.delete(id);
    }
}
