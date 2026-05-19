package com.academia.prompt;

import org.springframework.stereotype.Component;

@Component
public class RagPrompt {

    public String buildPrompt(String query) {
        return """
You are an expert AI research assistant with access to a knowledge base of academic and technical topics.

Answer the following question thoroughly and accurately. Provide:
1. A clear, direct answer
2. Key details and context
3. Relevant sources or references where applicable

Question:
%s

Provide a comprehensive, well-structured response.
""".stripIndent().formatted(query);
    }
}
