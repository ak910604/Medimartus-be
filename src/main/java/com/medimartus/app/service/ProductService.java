package com.medimartus.app.service;

import com.medimartus.app.dto.product.ProductRequest;
import com.medimartus.app.entity.ProductEntity;
import com.medimartus.app.repository.ProductRepository;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;
    public @Nullable List<ProductEntity> getPriorityProducts(ProductRequest productRequest) {
        return productRepository.findAllByPriority(1);
    }

    public ProductEntity getProductsByExactName(String productName) {
        if (productName == null || productName.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be empty");
        }
        return productRepository.findByProductNameIgnoreCase(productName.trim());
    }
}
