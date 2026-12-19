package com.novastack.promptpulse.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.novastack.promptpulse.dto.UsageResponse;
import com.novastack.promptpulse.service.UsageService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.novastack.promptpulse.dto.UsageRequest;
import com.novastack.promptpulse.model.UsageLog;

@RestController
@RequestMapping("/api/usages")
public class UsageController {

    private final UsageService usageService;

    public UsageController(UsageService usageService) {
        this.usageService = usageService;
    }

    @GetMapping
    public List<UsageResponse> getAllUsages() {
        return usageService.getAllUsages();
    }

@PostMapping
public ResponseEntity<UsageResponse> createUsage(
        @RequestBody UsageRequest request) {

    UsageLog savedUsage = usageService.recordUsage(
            request.getEngineerId(),
            request.getModelId(),
            request.getInputTokens(),
            request.getOutputTokens(),
            request.getPurpose()
    );

    UsageResponse response = new UsageResponse(savedUsage);

    return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(response);
}

}

