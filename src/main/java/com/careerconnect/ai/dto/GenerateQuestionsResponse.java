
package com.careerconnect.ai.dto;

import java.util.List;

public record GenerateQuestionsResponse(
    String jobTitle,
    List<String> questions
) {}

