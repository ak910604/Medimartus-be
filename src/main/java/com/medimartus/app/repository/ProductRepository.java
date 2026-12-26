package com.medimartus.app.repository;

import com.medimartus.app.entity.ProductEntity;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Integer> {
    @Nullable List<ProductEntity> findAllByPriority(int i);

    List<ProductEntity> findTop15ByProductNameContainingIgnoreCaseOrderByPriorityAsc(String trim);

    ProductEntity findByProductNameIgnoreCase(String trim);

    Optional<ProductEntity> findByProductKey(String productKey);

    // Fetches top 5 products with the same healthIssue, excluding the current product, ordered by priority
    List<ProductEntity> findTop5ByHeathIssueIgnoreCaseAndProductIdNotOrderByPriorityAsc(
            String healthIssue,
            Integer currentProductId
    );

    // Inherited findAll(Pageable pageable) handles pagination and priority sorting
    Page<ProductEntity> findAll(Pageable pageable);
}

