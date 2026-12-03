package se.lexicon.smartresumeevaluator.service;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import se.lexicon.smartresumeevaluator.dto.ResumeEvaluationRequest;
import se.lexicon.smartresumeevaluator.dto.ResumeEvaluationResponse;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
class OpenAiSmokeTest {

    @Autowired
    OpenAIService openAIService;

    @Disabled("live API call - run manually with OPENAI_API_KEY set")
    @Test
    void callsOpenAi() {

        String jobDescription = "Requires Spring Boot and Docker.";

        String resume = "Built a REST API using Java and Spring Boot.";

        ResumeEvaluationResponse answer =
                openAIService.processResumeQuery(new ResumeEvaluationRequest(jobDescription, resume));

        System.out.println(">>> OpenAI answered: " + answer);
        assertNotNull(answer);
        assertTrue(answer.score() >= 0 && answer.score() <= 100);
        assertNotNull(answer.strengths());
        assertNotNull(answer.missingSkills());
        assertNotNull(answer.feedback());
        assertFalse(answer.feedback().isBlank());
    }
}
