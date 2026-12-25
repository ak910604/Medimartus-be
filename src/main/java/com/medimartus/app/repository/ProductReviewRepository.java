package com.medimartus.app.repository;

import com.medimartus.app.entity.ProductReviewEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductReviewRepository extends JpaRepository<ProductReviewEntity, Long> {

    Page<ProductReviewEntity> findByProductIdOrderByCreatedAtDesc(Long productId, Pageable pageable);

    Optional<ProductReviewEntity> findByUserIdAndProductId(Long userId, Long productId);

    @Query("SELECT COALESCE(AVG(r.rating), 0.0) FROM ProductReviewEntity r WHERE r.productId = :productId")
    Double findAverageRatingByProductId(@Param("productId") Long productId);

    Long countByProductId(Long productId);

    // Fetches [rating, count] pairs for the star breakdown
    @Query("SELECT r.rating, COUNT(r) FROM ProductReviewEntity r WHERE r.productId = :productId GROUP BY r.rating")
    List<Object[]> findRatingCountsByProductId(@Param("productId") Long productId);
}
