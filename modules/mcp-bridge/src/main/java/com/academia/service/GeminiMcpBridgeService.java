package com.academia.service;

import com.academia.client.GeminiClient;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Primary
@Service
public class GeminiMcpBridgeService implements McpBridgeService {

    private final GeminiClient geminiClient;

    public GeminiMcpBridgeService(GeminiClient geminiClient) {
        this.geminiClient = geminiClient;
    }

    @Override
    public String execute(String command) {
        if (command == null || command.isBlank()) {
            return "No command was provided.";
        }
        String prompt = """
You are an MCP (Model Context Protocol) bridge assistant. Execute the following command or query by interpreting it and providing a structured response.

Command:
%s

Provide the execution result including status, output, and any relevant metadata.
""".stripIndent().formatted(command);
        return geminiClient.generateContent(prompt);
    }
}
