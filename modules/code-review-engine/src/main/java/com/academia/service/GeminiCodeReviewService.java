package com.academia.service;

import com.academia.client.GeminiClient;
import com.academia.prompt.CodeReviewPrompt;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Primary
@Service
public class GeminiCodeReviewService implements CodeReviewService {

    private final GeminiClient geminiClient;
    private final CodeReviewPrompt codeReviewPrompt;

    public GeminiCodeReviewService(GeminiClient geminiClient, CodeReviewPrompt codeReviewPrompt) {
        this.geminiClient = geminiClient;
        this.codeReviewPrompt = codeReviewPrompt;
    }

    @Override
    public String reviewCode(String code) {
        if (code == null || code.isBlank()) {
            return "No code was provided for review.";
        }
        String prompt = codeReviewPrompt.buildPrompt(code);
        return geminiClient.generateContent(prompt);
    }
}
