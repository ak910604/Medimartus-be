package com.medimartus.app.dto.review;

import jakarta.validation.constraints.*;

public record SaveReviewRequest(
        @NotNull(message = "Product ID is required")
        Long productId,

        @NotBlank(message = "Reviewer name is required")
        String reviewerName,

        @NotNull(message = "Rating is required")
        @Min(value = 1, message = "Rating must be at least 1")
        @Max(value = 5, message = "Rating cannot exceed 5")
        Integer rating,

        @Size(max = 2000, message = "Comment cannot exceed 2000 characters")
        String comment
) {}
