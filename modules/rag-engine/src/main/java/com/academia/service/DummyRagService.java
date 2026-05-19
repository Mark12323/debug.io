package com.academia.service;

import org.springframework.stereotype.Service;

@Service
public class DummyRagService implements RagService {

    @Override
    public String query(String question) {
        if (question == null || question.isBlank()) {
            return "No question was provided.";
        }
        return """
**Answer:** %s

This is a simulated RAG response. The query was received and processed through a dummy knowledge retrieval pipeline.

**Sources:**
- Academic Knowledge Base (cached)
- Technical Documentation Corpus

*Connect a Gemini API key for live AI-powered responses.*
""".stripIndent().formatted(question);
    }
}
