package com.careerconnect.repository;

import com.careerconnect.entity.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobApplicationRepository
        extends JpaRepository<JobApplication, Long> {

    boolean existsByStudentEmailIgnoreCaseAndJob_Id(
            String studentEmail,
            Long jobId
    );

    List<JobApplication> findByStudentEmailIgnoreCaseOrderByAppliedAtDesc(
            String studentEmail
    );
}
