package com.medimartus.app.service;

import com.medimartus.app.entity.ProductEntity;
import com.medimartus.app.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductSearchService {

    private static final int MIN_SEARCH_LENGTH = 3;

    @Autowired
    private ProductRepository productRepository;

    @Transactional(readOnly = true)
    public List<ProductEntity> searchByProductName(String query) {
        if (query == null || query.trim().length() < MIN_SEARCH_LENGTH) {
            throw new IllegalArgumentException("Search query must be at least 3 characters long.");
        }

        return productRepository.findTop15ByProductNameContainingIgnoreCaseOrderByPriorityAsc(query.trim());
    }
}

