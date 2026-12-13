
package com.careerconnect.ai;

import com.careerconnect.ai.dto.GenerateQuestionsRequest;
import com.careerconnect.ai.dto.GenerateQuestionsResponse;
import tools.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class AiQuestionService {

    private final RestClient restClient = RestClient.create();

    @Value("${openai.api-key:}")
    private String apiKey;

    @Value("${openai.model:gpt-4.1-mini}")
    private String model;

    public GenerateQuestionsResponse generateQuestions(
            GenerateQuestionsRequest request) {

        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException(
                    "AI API key is not configured on the backend."
            );
        }

        String prompt = """
                You are a technical interview preparation assistant.

                Generate exactly five useful interview questions for a
                fresher applying for the specified job.

                Job title: %s
                Job description: %s
                Student skills: %s
                Experience level: %s

                Requirements:
                - Make questions relevant to the job and the student's skills.
                - Include technical fundamentals and practical application.
                - Use clear, interview-appropriate language.
                - Return only five questions, one per line.
                - Do not include answers, introductions, or explanations.
                """.formatted(
                request.jobTitle(),
                request.jobDescription(),
                request.studentSkills(),
                request.experienceLevel()
        );

        Map<String, Object> requestBody = Map.of(
                "model", model,
                "input", prompt
        );

        JsonNode response = restClient.post()
                .uri("https://api.openai.com/v1/responses")
                .header("Authorization", "Bearer " + apiKey)
                .contentType(MediaType.APPLICATION_JSON)
                .body(requestBody)
                .retrieve()
                .body(JsonNode.class);

        if (response == null) {
            throw new IllegalStateException(
                    "The AI service returned an empty response."
            );
        }

        List<String> questions = extractQuestions(response);

        if (questions.size() != 5) {
            throw new IllegalStateException(
                    "The AI service did not return exactly five questions."
            );
        }

        return new GenerateQuestionsResponse(
                request.jobTitle(),
                questions
        );
    }

    private List<String> extractQuestions(JsonNode response) {

        List<String> questions = new ArrayList<>();
        StringBuilder outputText = new StringBuilder();

        JsonNode output = response.path("output");

        for (JsonNode item : output) {
            if (!"message".equals(item.path("type").asText())) {
                continue;
            }

            for (JsonNode content : item.path("content")) {
                if ("output_text".equals(
                        content.path("type").asText())) {

                    outputText.append(
                            content.path("text").asText("")
                    ).append("\n");
                }
            }
        }

        for (String line : outputText.toString().split("\\R")) {
            String question = line.trim()
                    .replaceFirst("^(?:\\d+[.)]\\s*|[-*]\\s*)", "")
                    .trim();

            if (!question.isBlank()) {
                questions.add(question);
            }
        }

        return questions;
    }
}

