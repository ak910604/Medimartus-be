package com.medimartus.app.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.medimartus.app.dto.category.CategoryResponse;
import com.medimartus.app.dto.category.DefaultListResponse;
import com.medimartus.app.service.BrandService;
import com.medimartus.app.service.ProductCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/brand")
public class BrandController {
    @Autowired
    private BrandService brandService;

    @GetMapping("/top")
    public ResponseEntity<CategoryResponse.DataListResponse> getTopBrand() throws JsonProcessingException {
        return ResponseEntity.ok(brandService.getTopBrand());
    }

    @GetMapping("/all")
    public ResponseEntity<DefaultListResponse> getAllBrand() throws JsonProcessingException {
        return ResponseEntity.ok(brandService.getAllBrand());
    }
}
