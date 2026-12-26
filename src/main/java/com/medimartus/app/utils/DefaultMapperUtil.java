package com.medimartus.app.utils;

import com.medimartus.app.dto.category.CategoryResponse;
import com.medimartus.app.entity.BrandEntity;
import com.medimartus.app.entity.HealthIssueEntity;
import com.medimartus.app.entity.ProductCategoryEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DefaultMapperUtil {
    public CategoryResponse.DataListResponse convertCategory(List<ProductCategoryEntity> categoryEntities) {
        List<CategoryResponse.DataItem> dataList = categoryEntities.stream()
                .map(entity -> new CategoryResponse.DataItem(
                        entity.getCategoryValue(),
                        entity.getCategoryKey(),
                        entity.getCategoryIcon()
                ))
                .toList();

        return new CategoryResponse.DataListResponse(dataList.size(), dataList);
    }

    public CategoryResponse.DataListResponse convertHealth(List<HealthIssueEntity> allHealthIssue) {
        List<CategoryResponse.DataItem> dataList = allHealthIssue.stream()
                .map(entity -> new CategoryResponse.DataItem(
                        entity.getHealthValue(),
                        entity.getHealthKey(),
                        entity.getHealthIcon()
                ))
                .toList();

        return new CategoryResponse.DataListResponse(dataList.size(), dataList);
    }

    public CategoryResponse.DataListResponse convertBrand(List<BrandEntity> brandEntities) {
        List<CategoryResponse.DataItem> dataList = brandEntities.stream()
                .map(entity -> new CategoryResponse.DataItem(
                        entity.getBrandValue(),
                        entity.getBrandKey(),
                        ""
                ))
                .toList();

        return new CategoryResponse.DataListResponse(dataList.size(), dataList);
    }
}
