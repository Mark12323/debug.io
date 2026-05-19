package com.academia.web;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.academia")
public class AiAcademicSystemApplication {
    public static void main(String[] args) {
        SpringApplication.run(AiAcademicSystemApplication.class, args);
    }
}