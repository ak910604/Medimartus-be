package com.medimartus.app.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.medimartus.app.dao.ProductsDao;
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
    private ProductsDao productsDao;
    @Autowired
    private ProductRepository productRepository;

    public @Nullable List<ProductEntity> getPriorityProducts(ProductRequest productRequest) {
        return productRepository.findAllByPriority(1);
    }

    public ProductEntity getProductsByExactKey(String productKey) throws JsonProcessingException {
        if (productKey == null || productKey.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be empty");
        }
        return productsDao.getProductByProductKey(productKey.trim());
    }
}
