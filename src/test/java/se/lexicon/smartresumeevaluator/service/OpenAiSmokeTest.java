package se.lexicon.smartresumeevaluator.service;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
class OpenAiSmokeTest {

    @Autowired
    ChatClient.Builder chatClientBuilder;

    @Disabled("live API call - run manually with OPENAI_API_KEY set")
    @Test
    void callsOpenAi() {
        String answer = chatClientBuilder.build()
                .prompt()
                .system("You are a terse assistant.")
                .user("Reply with exactly: OK")
                .call()
                .content();

        System.out.println(">>> OpenAI answered: " + answer);
        assertNotNull(answer);
        assertFalse(answer.isBlank());
    }
}
