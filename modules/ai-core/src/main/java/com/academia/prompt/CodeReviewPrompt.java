package com.academia.prompt;

import org.springframework.stereotype.Component;

@Component
public class CodeReviewPrompt {

    public String buildPrompt(String code) {
        return """
You are an expert academic code reviewer. Review the following code and provide feedback on:
1. Code quality and best practices
2. Potential bugs or issues
3. Performance considerations
4. Suggestions for improvement

Focus on clarity, correctness, and educational value.

```java
%s
```

Please provide a structured review.
""".stripIndent().formatted(code);
    }
}
