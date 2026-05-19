package com.academia.controller;

import com.academia.service.CodeReviewService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ReviewWebController {

    private final CodeReviewService codeReviewService;

    public ReviewWebController(CodeReviewService codeReviewService) {
        this.codeReviewService = codeReviewService;
    }

    @GetMapping("/review")
    public String reviewPage() {
        return "review";
    }

    @PostMapping("/review")
    public String submitReview(@RequestParam("code") String code, Model model) {
        String result = codeReviewService.reviewCode(code);
        model.addAttribute("result", result);
        model.addAttribute("submittedCode", code);
        return "review";
    }
}
