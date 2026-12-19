package com.medimartus.app.repository;

import com.medimartus.app.entity.ProductEntity;
import org.jspecify.annotations.Nullable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Integer> {
    @Nullable List<ProductEntity> findAllByPriority(int i);

    List<ProductEntity> findTop15ByProductNameContainingIgnoreCaseOrderByPriorityAsc(String trim);

    ProductEntity findByProductNameIgnoreCase(String trim);

    ProductEntity findByProductKey(String productKey);
}

