package com.academia.controller;

import com.academia.service.NerService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class NerWebController {

    private final NerService nerService;

    public NerWebController(NerService nerService) {
        this.nerService = nerService;
    }

    @GetMapping("/ner")
    public String nerPage() {
        return "ner";
    }

    @PostMapping("/ner")
    public String analyzeEntities(@RequestParam("text") String text, Model model) {
        String result = nerService.analyzeEntities(text);
        model.addAttribute("result", result);
        model.addAttribute("submittedText", text);
        return "ner";
    }
}
