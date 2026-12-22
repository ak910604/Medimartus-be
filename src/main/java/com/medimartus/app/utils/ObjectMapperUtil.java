package com.medimartus.app.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.medimartus.app.entity.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ObjectMapperUtil {
    @Autowired
    private ObjectMapper objectMapper;

    public ProductEntity unwrapData(String data) throws JsonProcessingException {
        return objectMapper.readValue(data, new TypeReference<ProductEntity>() {
        });
    }

    public List<ProductCategoryEntity> unwrapProductCategory(String data) throws JsonProcessingException {
        return objectMapper.readValue(data, new TypeReference<List<ProductCategoryEntity>>() {
        });
    }

    public String wrapData(Object data) throws JsonProcessingException {
        return objectMapper.writeValueAsString(data);
    }

    public List<BodyPartEntity> unwrapBodyPart(String data) throws JsonProcessingException {
        return objectMapper.readValue(data, new TypeReference<List<BodyPartEntity>>() {
        });
    }

    public List<HealthIssueEntity> unwrapHealthIssue(String data) throws JsonProcessingException {
        return objectMapper.readValue(data, new TypeReference<List<HealthIssueEntity>>() {
        });
    }

    public List<BrandEntity> unwrapBrand(String data) throws JsonProcessingException {
        return objectMapper.readValue(data, new TypeReference<List<BrandEntity>>() {
        });
    }
}
