package se.lexicon.smartresumeevaluator.dto;

import java.util.List;

public record ResumeEvaluationResponse(
        int score,
        List<String> strengths,
        List<String> missingSkills,
        String feedback
) {
}
