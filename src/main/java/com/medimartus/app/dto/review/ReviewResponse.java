package com.medimartus.app.dto.review;

import java.time.LocalDateTime;


public record ReviewResponse(
        Long reviewId,
        Long productId,
        Long userId,
        String reviewerName,
        Integer rating,
        String comment,
        Boolean isVerifiedPurchase,
        LocalDateTime createdAt
) {}
