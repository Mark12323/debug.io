package com.academia.controller;

import com.academia.service.RagService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RagWebController {

    private final RagService ragService;

    public RagWebController(RagService ragService) {
        this.ragService = ragService;
    }

    @GetMapping("/rag")
    public String ragPage() {
        return "rag";
    }

    @PostMapping("/rag")
    public String query(@RequestParam("query") String query, Model model) {
        String result = ragService.query(query);
        model.addAttribute("result", result);
        model.addAttribute("submittedQuery", query);
        return "rag";
    }
}
