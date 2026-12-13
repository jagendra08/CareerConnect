package com.careerconnect.service;

import com.careerconnect.entity.Job;
import com.careerconnect.repository.JobRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class JobService {

    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    // Read all jobs
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    // Read one job by ID
    public Job getJobById(Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Job not found with ID: " + id
                ));
    }

    // Create a new job
    public Job createJob(Job job) {
        job.setId(null);
        return jobRepository.save(job);
    }

    // Update an existing job
    public Job updateJob(Long id, Job updatedJob) {

        Job existingJob = getJobById(id);

        existingJob.setTitle(updatedJob.getTitle());
        existingJob.setCompany(updatedJob.getCompany());
        existingJob.setLocation(updatedJob.getLocation());
        existingJob.setJobType(updatedJob.getJobType());
        existingJob.setExperience(updatedJob.getExperience());
        existingJob.setSalary(updatedJob.getSalary());
        existingJob.setDescription(updatedJob.getDescription());
        existingJob.setDeadline(updatedJob.getDeadline());
        existingJob.setSkills(updatedJob.getSkills());
        existingJob.setRequirements(updatedJob.getRequirements());

         return jobRepository.save(existingJob);
    }

    // Delete a job
    public void deleteJob(Long id) {
        Job existingJob = getJobById(id);
        jobRepository.delete(existingJob);
    }
}
