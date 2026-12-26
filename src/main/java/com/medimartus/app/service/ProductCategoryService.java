package com.medimartus.app.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.medimartus.app.dao.ProductCategoryDao;
import com.medimartus.app.dto.category.CategoryResponse;
import com.medimartus.app.dto.category.DefaultListResponse;
import com.medimartus.app.entity.HealthIssueEntity;
import com.medimartus.app.entity.ProductCategoryEntity;
import com.medimartus.app.utils.DefaultMapperUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class ProductCategoryService {
    @Autowired
    private ProductCategoryDao productCategoryDao;
    @Autowired
    private DefaultMapperUtil defaultMapperUtil;

    public CategoryResponse.DataListResponse getTopCategory() throws JsonProcessingException {
        List<ProductCategoryEntity> categoryEntities = productCategoryDao.getTopCategory();
        return defaultMapperUtil.convert(categoryEntities.stream()
                .collect(Collectors.toMap(
                        ProductCategoryEntity::getCategoryValue,
                        ProductCategoryEntity::getCategoryKey,
                        (existing, replacement) -> existing,
                        LinkedHashMap::new
                )));
    }

    public DefaultListResponse getAllCategory() throws JsonProcessingException {
        List<ProductCategoryEntity> categoryEntities = productCategoryDao.getAllCategory();
        return new DefaultListResponse(categoryEntities.size(), categoryEntities.stream()
                .collect(Collectors.toMap(
                        ProductCategoryEntity::getCategoryValue,
                        ProductCategoryEntity::getCategoryKey,
                        (existing, replacement) -> existing,
                        LinkedHashMap::new
                ))
        );
    }
}
