package com.academia.controller;

import com.academia.service.McpBridgeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class McpWebController {

    private final McpBridgeService mcpBridgeService;

    public McpWebController(McpBridgeService mcpBridgeService) {
        this.mcpBridgeService = mcpBridgeService;
    }

    @GetMapping("/mcp")
    public String mcpPage() {
        return "mcp";
    }

    @PostMapping("/mcp")
    public String execute(@RequestParam("command") String command, Model model) {
        String result = mcpBridgeService.execute(command);
        model.addAttribute("result", result);
        model.addAttribute("submittedCommand", command);
        return "mcp";
    }
}
