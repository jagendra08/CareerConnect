
package com.careerconnect.ai;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.careerconnect.ai.dto.GenerateQuestionsRequest;
import com.careerconnect.ai.dto.GenerateQuestionsResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/ai")
public class AiQuestionController {

    private final AiQuestionService aiQuestionService;

    public AiQuestionController(AiQuestionService aiQuestionService) {
        this.aiQuestionService = aiQuestionService;
    }

    @PostMapping("/interview-questions")
    public ResponseEntity<GenerateQuestionsResponse> generateQuestions(
            @Valid @RequestBody GenerateQuestionsRequest request) {

        GenerateQuestionsResponse response =
                aiQuestionService.generateQuestions(request);

        return ResponseEntity.ok(response);
    }
}

