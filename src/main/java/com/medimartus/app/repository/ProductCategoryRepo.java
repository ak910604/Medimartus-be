package com.medimartus.app.repository;

import com.medimartus.app.entity.ProductCategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductCategoryRepo extends JpaRepository<ProductCategoryEntity, Integer> {
    List<ProductCategoryEntity> findAllByTopCategory(Boolean aTrue);
}
