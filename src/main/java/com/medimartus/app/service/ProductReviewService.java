package com.medimartus.app.service;

import com.medimartus.app.dto.review.ProductReviewSummaryResponse;
import com.medimartus.app.dto.review.ReviewResponse;
import com.medimartus.app.dto.review.SaveReviewRequest;
import com.medimartus.app.entity.ProductReviewEntity;
import com.medimartus.app.repository.OrderRepository;
import com.medimartus.app.repository.ProductReviewRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class ProductReviewService {

    private final ProductReviewRepository reviewRepository;
    private final OrderRepository orderRepository;

    public ProductReviewService(ProductReviewRepository reviewRepository, OrderRepository orderRepository) {
        this.reviewRepository = reviewRepository;
        this.orderRepository = orderRepository;
    }

    @Transactional
    public ReviewResponse saveOrUpdateReview(Long userId, SaveReviewRequest request) {
        // 1. Verify purchase against delivered orders
//        boolean hasPurchased = orderRepository.hasUserPurchasedProduct(userId, request.productId());
//        if (!hasPurchased) {
//            throw new IllegalStateException("Only customers who have purchased and received this product can submit a review.");
//        }

        // 2. Fetch existing review or create new
        ProductReviewEntity entity = reviewRepository
                .findByUserIdAndProductId(userId, request.productId())
                .orElseGet(ProductReviewEntity::new);

        entity.setProductId(request.productId());
        entity.setUserId(userId);
        entity.setReviewerName(request.reviewerName());
        entity.setRating(request.rating());
        entity.setComment(request.comment());
        entity.setIsVerifiedPurchase(true);

        ProductReviewEntity saved = reviewRepository.save(entity);
        return mapToResponse(saved);
    }

    @Transactional(readOnly = true)
    public ProductReviewSummaryResponse getReviewsByProductId(Long productId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<ProductReviewEntity> reviewPage = reviewRepository.findByProductIdOrderByCreatedAtDesc(productId, pageable);

        List<ReviewResponse> reviews = reviewPage.getContent()
                .stream()
                .map(this::mapToResponse)
                .toList();

        Double avgRating = reviewRepository.findAverageRatingByProductId(productId);
        Long totalCount = reviewRepository.countByProductId(productId);
        double roundedAvg = Math.round(avgRating * 10.0) / 10.0;

        // Build 5-star to 1-star breakdown initialized with 0L
        Map<Integer, Long> breakdown = new LinkedHashMap<>();
        for (int star = 5; star >= 1; star--) {
            breakdown.put(star, 0L);
        }
        for (Object[] row : reviewRepository.findRatingCountsByProductId(productId)) {
            Integer star = ((Number) row[0]).intValue();
            Long count = ((Number) row[1]).longValue();
            breakdown.put(star, count);
        }

        return new ProductReviewSummaryResponse(
                productId,
                roundedAvg,
                totalCount,
                breakdown,
                reviewPage.getNumber(),
                reviewPage.getTotalPages(),
                reviewPage.hasNext(),
                reviews
        );
    }

    private ReviewResponse mapToResponse(ProductReviewEntity entity) {
        return new ReviewResponse(
                entity.getReviewId(),
                entity.getProductId(),
                entity.getUserId(),
                entity.getReviewerName(),
                entity.getRating(),
                entity.getComment(),
                entity.getIsVerifiedPurchase(),
                entity.getCreatedAt()
        );
    }
}
