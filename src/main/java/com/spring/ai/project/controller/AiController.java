package com.spring.ai.project.controller;

import com.spring.ai.project.service.AiService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai")
public class AiController {

    private final AiService aiService;

    public AiController(AiService aiService) {
        this.aiService = aiService;
    }

    @GetMapping("/ask")
    public ResponseEntity<String> askToAi(
            @RequestParam String question,
            @RequestParam(defaultValue = "codellama:latest") String model) {

        return ResponseEntity.ok(aiService.askToAi(question, model));
    }
}
