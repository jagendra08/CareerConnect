package com.careerconnect.service;

import com.careerconnect.dto.ApplicationRequest;
import com.careerconnect.dto.ApplicationResponse;
import com.careerconnect.entity.Job;
import com.careerconnect.entity.JobApplication;
import com.careerconnect.repository.JobApplicationRepository;
import com.careerconnect.repository.JobRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Locale;

@Service
public class JobApplicationService {

    private final JobApplicationRepository applicationRepository;
    private final JobRepository jobRepository;

    public JobApplicationService(
            JobApplicationRepository applicationRepository,
            JobRepository jobRepository) {
        this.applicationRepository = applicationRepository;
        this.jobRepository = jobRepository;
    }

    @Transactional
    public ApplicationResponse apply(ApplicationRequest request) {

        String email = request.getStudentEmail()
                .trim()
                .toLowerCase(Locale.ROOT);

        Job job = jobRepository.findById(request.getJobId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "The selected job was not found"
                ));

        if (applicationRepository
                .existsByStudentEmailIgnoreCaseAndJob_Id(
                        email, request.getJobId())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "You have already applied to this job with this email"
            );
        }

        JobApplication application = new JobApplication();
        application.setJob(job);
        application.setStudentName(request.getStudentName().trim());
        application.setStudentEmail(email);
        application.setCoverLetter(request.getCoverLetter());
        application.setStatus("PENDING");

        JobApplication saved = applicationRepository.save(application);

        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<ApplicationResponse> getApplicationsByEmail(String email) {

        if (email == null || email.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Email is required"
            );
        }

        return applicationRepository
                .findByStudentEmailIgnoreCaseOrderByAppliedAtDesc(
                        email.trim()
                )
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private ApplicationResponse toResponse(JobApplication application) {
        Job job = application.getJob();

        return new ApplicationResponse(
                application.getId(),
                job.getId(),
                job.getTitle(),
                job.getCompany(),
                application.getStudentName(),
                application.getStudentEmail(),
                application.getStatus(),
                application.getAppliedAt()
        );
    }
}
