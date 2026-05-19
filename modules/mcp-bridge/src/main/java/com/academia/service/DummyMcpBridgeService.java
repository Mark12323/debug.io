package com.academia.service;

import org.springframework.stereotype.Service;

@Service
public class DummyMcpBridgeService implements McpBridgeService {

    @Override
    public String execute(String command) {
        if (command == null || command.isBlank()) {
            return "No command was provided.";
        }
        return """
MCP Bridge — Command Execution Report
======================================
Command: %s
Status:  SIMULATED (dummy mode)
Duration: 0.42ms

Output:
  [MCP Bridge] Received command. Processing through simulated pipeline...
  [MCP Bridge] Command interpreted and acknowledged.

Note: Connect a Gemini API key for live AI-powered MCP bridge execution.
""".stripIndent().formatted(command);
    }
}
