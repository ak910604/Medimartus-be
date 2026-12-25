package com.medimartus.app.dto.review;

import java.util.List;
import java.util.Map;

public record ProductReviewSummaryResponse(
        Long productId,
        Double averageRating,
        Long totalReviews,
        Map<Integer, Long> ratingBreakdown,
        int currentPage,
        int totalPages,
        boolean hasNext,
        List<ReviewResponse> reviews
) {}
