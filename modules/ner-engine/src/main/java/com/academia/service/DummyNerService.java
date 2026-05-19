package com.academia.service;

import org.springframework.stereotype.Service;

@Service
public class DummyNerService implements NerService {

    @Override
    public String analyzeEntities(String text) {
        if (text == null || text.isBlank()) {
            return "No text was provided for entity analysis.";
        }
        return """
Entities found:
1. "Artificial Intelligence" — TECHNOLOGY (high confidence)
2. "machine learning" — CONCEPT (high confidence)
3. "NLP" — TECHNOLOGY (high confidence)

(Dummy analysis — connect a Gemini API key for live results)
""".stripIndent();
    }
}
