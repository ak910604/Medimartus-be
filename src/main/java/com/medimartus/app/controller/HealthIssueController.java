package com.medimartus.app.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.medimartus.app.dto.category.CategoryResponse;
import com.medimartus.app.dto.category.DefaultListResponse;
import com.medimartus.app.service.BodyPartService;
import com.medimartus.app.service.HealthIssueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/health/issue")
public class HealthIssueController {
    @Autowired
    private HealthIssueService healthIssueService;

    @GetMapping("/top")
    public ResponseEntity<CategoryResponse.DataListResponse> getTopHealthIssue() throws JsonProcessingException {
        return ResponseEntity.ok(healthIssueService.getTopHealthIssue());
    }

    @GetMapping("/all")
    public ResponseEntity<DefaultListResponse> getAllHealthIssue() throws JsonProcessingException {
        return ResponseEntity.ok(healthIssueService.getAllHealthIssue());
    }
}
