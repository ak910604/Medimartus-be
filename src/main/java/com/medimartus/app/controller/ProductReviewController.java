package com.medimartus.app.controller;

import com.medimartus.app.dto.review.ProductReviewSummaryResponse;
import com.medimartus.app.dto.review.ReviewResponse;
import com.medimartus.app.dto.review.SaveReviewRequest;
import com.medimartus.app.service.ProductReviewService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/reviews")
public class ProductReviewController {

    private final ProductReviewService reviewService;

    public ProductReviewController(ProductReviewService reviewService) {
        this.reviewService = reviewService;
    }

    // Example: GET /api/reviews/product/1?page=0&size=10
    @GetMapping("/product/{productId}")
    public ResponseEntity<Map<String, Object>> getProductReviews(
            @PathVariable Long productId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        ProductReviewSummaryResponse summary = reviewService.getReviewsByProductId(productId, page, size);
        return ResponseEntity.ok(Map.of("data", summary));
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> saveProductReview(
            @Valid @RequestBody SaveReviewRequest request,
            Authentication authentication) {

        Long userId = Long.parseLong(authentication.getName());
        try {
            ReviewResponse savedReview = reviewService.saveOrUpdateReview(userId, request);
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "message", "Review submitted successfully",
                    "data", savedReview
            ));
        } catch (IllegalStateException ex) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Map.of(
                    "error", ex.getMessage()
            ));
        }
    }
}
