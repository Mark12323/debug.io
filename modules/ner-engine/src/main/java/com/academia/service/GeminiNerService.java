package com.academia.service;

import com.academia.client.GeminiClient;
import com.academia.prompt.NerPrompt;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Primary
@Service
public class GeminiNerService implements NerService {

    private final GeminiClient geminiClient;
    private final NerPrompt nerPrompt;

    public GeminiNerService(GeminiClient geminiClient, NerPrompt nerPrompt) {
        this.geminiClient = geminiClient;
        this.nerPrompt = nerPrompt;
    }

    @Override
    public String analyzeEntities(String text) {
        if (text == null || text.isBlank()) {
            return "No text was provided for entity analysis.";
        }
        String prompt = nerPrompt.buildPrompt(text);
        return geminiClient.generateContent(prompt);
    }
}
