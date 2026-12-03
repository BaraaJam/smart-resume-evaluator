package se.lexicon.smartresumeevaluator.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import se.lexicon.smartresumeevaluator.dto.ResumeEvaluationRequest;
import se.lexicon.smartresumeevaluator.dto.ResumeEvaluationResponse;
import se.lexicon.smartresumeevaluator.service.OpenAIService;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class ResumeEvaluationController {

    private final OpenAIService openAIService;

    @PostMapping("/resume-evaluations")
    public ResumeEvaluationResponse processResumeQuery(@RequestBody @Valid ResumeEvaluationRequest userData) {
        return openAIService.processResumeQuery(userData);
    }
}
