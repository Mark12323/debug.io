package com.academia.controller;

import com.academia.dto.CodeReviewRequest;
import org.springframework.web.bind.annotation.*;
import com.academia.service.CodeReviewFacade;

import java.util.Map;

@RestController
@RequestMapping("/api/review")
public class CodeReviewController {

    private final CodeReviewFacade codeReviewFacade;

    public CodeReviewController(CodeReviewFacade codeReviewFacade) {
        this.codeReviewFacade = codeReviewFacade;
    }

    @PostMapping
    public Map<String, String> reviewCode(@RequestBody CodeReviewRequest request) {
        String result = codeReviewFacade.review(request.getCode());
        return Map.of("message", result);
    }

    @GetMapping("/test")
    public String test() {
        return "working";
    }
}