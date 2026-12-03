package se.lexicon.smartresumeevaluator.service;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
class OpenAiSmokeTest {

    @Autowired
    OpenAIService openAIService;

    @Disabled("live API call - run manually with OPENAI_API_KEY set")
    @Test
    void callsOpenAi() {

        String resume =  "Built a REST API using Java and Spring Boot.";

        String jobDescription  = "Requires Spring Boot and Docker.";

        String answer = openAIService.processResumeQuery(resume, jobDescription);

        System.out.println(">>> OpenAI answered: " + answer);
        assertNotNull(answer);
        assertFalse(answer.isBlank());
    }
}
