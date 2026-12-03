package se.lexicon.smartresumeevaluator.dto;

import jakarta.validation.constraints.NotBlank;

public record ResumeEvaluationRequest(

        @NotBlank(message = "Job description cannot be blank")
        String jobDescription,

        @NotBlank(message = "Resume cannot be blank")
        String resume
) {
}
