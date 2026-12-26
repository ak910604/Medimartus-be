package com.medimartus.app.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.medimartus.app.dto.category.CategoryResponse;
import com.medimartus.app.dto.category.DefaultListResponse;
import com.medimartus.app.service.ProductCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/category")
public class ProductCategoryController {
    @Autowired
    private ProductCategoryService productCategoryService;

    @GetMapping("/top")
    public ResponseEntity<CategoryResponse.DataListResponse> getTopProductCategory() throws JsonProcessingException {
        return ResponseEntity.ok(productCategoryService.getTopCategory());
    }

    @GetMapping("/all")
    public ResponseEntity<DefaultListResponse> getAllProductCategory() throws JsonProcessingException {
        return ResponseEntity.ok(productCategoryService.getAllCategory());
    }
}
