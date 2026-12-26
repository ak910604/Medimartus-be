package com.medimartus.app.controller;

import com.medimartus.app.dto.newsletter.NewsletterSubscribeRequest;
import com.medimartus.app.dto.newsletter.NewsletterSubscribeResponse;
import com.medimartus.app.service.NewsletterService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/newsletter")
public class NewsletterController {

    private final NewsletterService newsletterService;

    public NewsletterController(NewsletterService newsletterService) {
        this.newsletterService = newsletterService;
    }

    @PostMapping("/subscribe")
    public ResponseEntity<NewsletterSubscribeResponse> subscribe(
            @Valid @RequestBody NewsletterSubscribeRequest request,
            Authentication authentication) {

        Long userId = extractUserId(authentication);
        NewsletterSubscribeResponse response = newsletterService.subscribe(request.getEmail(), userId);

        return ResponseEntity.ok(response);
    }

    private Long extractUserId(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return null;
        }
        // Adjust if your JWT filter stores a custom UserDetails/Principal object instead of userId string
        try {
            return Long.parseLong(authentication.getName());
        } catch (NumberFormatException ex) {
            return null;
        }
    }
}
