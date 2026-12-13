
package com.careerconnect.ai.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record GenerateQuestionsRequest(

    @NotBlank(message = "Job title is required")
    @Size(max = 120, message = "Job title must not exceed 120 characters")
    String jobTitle,

    @NotBlank(message = "Job description is required")
    @Size(max = 4000, message = "Job description must not exceed 4000 characters")
    String jobDescription,

    @NotBlank(message = "Student skills are required")
    @Size(max = 1000, message = "Student skills must not exceed 1000 characters")
    String studentSkills,

    @NotBlank(message = "Experience level is required")
    @Size(max = 50, message = "Experience level must not exceed 50 characters")
    String experienceLevel

) {}

