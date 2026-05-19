package com.academia.service;

import org.springframework.stereotype.Service;

@Service
public class DummyCodeReviewService implements CodeReviewService {

    @Override
    public String reviewCode(String code) {
        if (code == null || code.isBlank()) {
            return "No code was provided for review.";
        }

        return "Dummy review successful: the submitted code was received and analyzed.";
    }
}