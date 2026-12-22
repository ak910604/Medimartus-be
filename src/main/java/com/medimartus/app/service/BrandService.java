package com.medimartus.app.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.medimartus.app.dao.BrandDao;
import com.medimartus.app.dto.category.DefaultListResponse;
import com.medimartus.app.entity.BrandEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class BrandService {
    @Autowired
    private BrandDao brandDao;
    public DefaultListResponse getTopBrand() throws JsonProcessingException {
        List<BrandEntity> brandEntities = brandDao.getTopBrand();
        return new DefaultListResponse(brandEntities.size(), brandEntities.stream()
                .collect(Collectors.toMap(
                        BrandEntity::getBrandValue,
                        BrandEntity::getBrandKey,
                        (existing, replacement) -> existing,
                        LinkedHashMap::new
                ))
        );
    }

    public DefaultListResponse getAllBrand() throws JsonProcessingException {
        List<BrandEntity> brandEntities = brandDao.getAllBrand();
        return new DefaultListResponse(brandEntities.size(), brandEntities.stream()
                .collect(Collectors.toMap(
                        BrandEntity::getBrandValue,
                        BrandEntity::getBrandKey,
                        (existing, replacement) -> existing,
                        LinkedHashMap::new
                ))
        );
    }
}
