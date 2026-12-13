package com.careerconnect.controller;

import com.careerconnect.entity.Job;
import com.careerconnect.service.JobService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import jakarta.validation.Valid;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    // GET /api/jobs
    @GetMapping
    public List<Job> getAllJobs() {
        return jobService.getAllJobs();
    }

    // GET /api/jobs/{id}
    @GetMapping("/{id}")
    public Job getJobById(@PathVariable Long id) {
        return jobService.getJobById(id);
    }

    // POST /api/jobs
    @PostMapping
public Job createJob(@Valid @RequestBody Job job) {
    return jobService.createJob(job);
}

    // PUT /api/jobs/{id}
   @PutMapping("/{id}")
public Job updateJob(
        @PathVariable Long id,
        @Valid @RequestBody Job job) {

    return jobService.updateJob(id, job);
}

    // DELETE /api/jobs/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJob(@PathVariable Long id) {

        jobService.deleteJob(id);

        return ResponseEntity.noContent().build();
    }
}
