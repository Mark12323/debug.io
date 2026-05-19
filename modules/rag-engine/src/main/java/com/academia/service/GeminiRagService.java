package com.academia.service;

import com.academia.client.GeminiClient;
import com.academia.prompt.RagPrompt;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Primary
@Service
public class GeminiRagService implements RagService {

    private final GeminiClient geminiClient;
    private final RagPrompt ragPrompt;

    public GeminiRagService(GeminiClient geminiClient, RagPrompt ragPrompt) {
        this.geminiClient = geminiClient;
        this.ragPrompt = ragPrompt;
    }

    @Override
    public String query(String question) {
        if (question == null || question.isBlank()) {
            return "No question was provided.";
        }
        String prompt = ragPrompt.buildPrompt(question);
        return geminiClient.generateContent(prompt);
    }
}
