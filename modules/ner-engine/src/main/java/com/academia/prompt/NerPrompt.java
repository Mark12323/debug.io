package com.academia.prompt;

import org.springframework.stereotype.Component;

@Component
public class NerPrompt {

    public String buildPrompt(String text) {
        return """
You are an expert NLP Named Entity Recognition system. Analyze the following text and extract all named entities.

For each entity, provide:
1. The entity text
2. The entity type (PERSON, ORGANIZATION, LOCATION, DATE, TECHNOLOGY, CONCEPT, PRODUCT, EVENT, etc.)
3. A brief confidence assessment

Format the output as a structured list.

Text:
%s

Return only the extracted entities in a clear format.
""".stripIndent().formatted(text);
    }
}
