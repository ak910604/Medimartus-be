package com.medimartus.app.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.medimartus.app.entity.ProductEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ObjectMapperUtil {
    @Autowired
    private ObjectMapper objectMapper;

    public ProductEntity unwrapData(String data) throws JsonProcessingException {
        return objectMapper.readValue(data, new TypeReference<ProductEntity>() {
        });
    }

    public String wrapData(Object data) throws JsonProcessingException {
        return objectMapper.writeValueAsString(data);
    }
}
