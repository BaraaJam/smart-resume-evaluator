package se.lexicon.smartresumeevaluator.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class OpenAIService {

    private final ChatClient chatClient;

    public OpenAIService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String processSimpleChatQuery(String query) {
        return chatClient.prompt()
                .user(query)
                .call()
                .content();
    }

    public String processResumeQuery(String resume, String jobDescription) {

        String systemText  = """
        You are a technical resume reviewer. Compare the resume with the requirements in the job description.
        Give feedback under three headings:
        Strengths: Name the job requirements the resume supports. For each one, point to the evidence in the resume.
        Requirements not shown: List job requirements the resume does not provide enough evidence for. Say “not shown in the resume,” not “the candidate doesn’t have this skill.”
        Suggestions: Give specific ways to improve the resume. If the person has relevant experience they haven’t listed, suggest how they could describe it. Do not invent experience.
        Keep the feedback short. Focus only on job-related evidence. Do not make a hiring decision.
        """;

        return chatClient.prompt()
                .system(sp -> sp.text(systemText))
                .user(sp -> sp.text("Resume: {resume}\n" +
                                "Job description: {jobDescription}")
                        .param("resume", resume)
                        .param("jobDescription", jobDescription))
                .call()
                .content();
    }
}
