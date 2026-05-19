package com.academia.service;

import org.springframework.stereotype.Service;

@Service
public class CodeReviewFacade {

    private final CodeReviewService codeReviewService;

    public CodeReviewFacade(CodeReviewService codeReviewService) {
        this.codeReviewService = codeReviewService;
    }

    public String review(String code) {
        return codeReviewService.reviewCode(code);
    }
}