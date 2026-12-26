package com.medimartus.app.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.medimartus.app.dao.ProductsDao;
import com.medimartus.app.dto.product.PagedProductResponse;
import com.medimartus.app.dto.product.ProductDto;
import com.medimartus.app.dto.product.ProductRequest;
import com.medimartus.app.dto.product.RelatedProductResponse;
import com.medimartus.app.entity.ProductEntity;
import com.medimartus.app.repository.ProductRepository;
import com.medimartus.app.utils.ProductMapperUtil;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class ProductService {
    @Autowired
    private ProductsDao productsDao;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private ProductMapperUtil productMapperUtil;

    public @Nullable List<ProductDto> getPriorityProducts() {
        List<ProductEntity> productEntities = productRepository.findAllByPriority(1);
        return productMapperUtil.toDtoList(productEntities);

    }

    public ProductEntity getProductsByExactKey(String productKey) throws JsonProcessingException {
        if (productKey == null || productKey.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be empty");
        }
        return productsDao.getProductByProductKey(productKey.trim());
    }

    @Transactional(readOnly = true)
    public PagedProductResponse getProducts(int page, int size, String sortDir) {
        int safePage = Math.max(page, 0);
        int safeSize = Math.min(Math.max(size, 1), 100); // Cap max page size at 100

        Sort.Order priorityOrder = "desc".equalsIgnoreCase(sortDir)
                ? Sort.Order.desc("priority").nullsLast()
                : Sort.Order.asc("priority").nullsLast();

        Sort sort = Sort.by(priorityOrder, Sort.Order.asc("priority"));
        Pageable pageable = PageRequest.of(safePage, safeSize, sort);

        Page<ProductEntity> productPage = productRepository.findAll(pageable);
        List<ProductEntity> products = productPage.getContent();

        return new PagedProductResponse(
                products.stream()
                        .map(this::mapToResponse)
                        .toList(),
                productPage.getNumber(),
                productPage.getSize(),
                productPage.getTotalElements(),
                productPage.getTotalPages(),
                productPage.hasNext(),
                productPage.hasPrevious()
        );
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
