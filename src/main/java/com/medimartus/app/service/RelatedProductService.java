package com.medimartus.app.service;

import com.medimartus.app.dto.product.RelatedProductResponse;
import com.medimartus.app.entity.ProductEntity;
import org.springframework.stereotype.Component;


import com.medimartus.app.repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Service
public class RelatedProductService {

    private final ProductRepository productRepository;

    public RelatedProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Transactional(readOnly = true)
    public List<RelatedProductResponse> getRelatedProducts(String productKey) {
        ProductEntity currentProduct = productRepository.findByProductKey(productKey)
                .orElseThrow(() -> new EntityNotFoundException("Product not found with key: " + productKey));

        String healthIssue = currentProduct.getHeathIssue();
        if (healthIssue == null || healthIssue.isBlank()) {
            return Collections.emptyList();
        }

        List<ProductEntity> relatedProducts = productRepository
                .findTop5ByHeathIssueIgnoreCaseAndProductIdNotOrderByPriorityAsc(
                        healthIssue.trim(),
                        currentProduct.getProductId()
                );

        return relatedProducts.stream()
                .map(this::mapToResponse)
                .toList();
    }

    private RelatedProductResponse mapToResponse(ProductEntity product) {
        return new RelatedProductResponse(
                product.getProductId(),
                product.getProductName(),
                product.getShortDescription(),
                product.getSellingPrice(),
                product.getMrp(),
                ""
        );
    }
}
