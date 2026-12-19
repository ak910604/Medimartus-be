package com.medimartus.app.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.medimartus.app.dto.product.ProductRequest;
import com.medimartus.app.entity.ProductEntity;
import com.medimartus.app.service.ProductCsvService;
import com.medimartus.app.service.ProductSearchService;
import com.medimartus.app.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;
    @Autowired
    private ProductCsvService productCsvService;
    @Autowired
    private ProductSearchService productSearchService;

    @PostMapping(value = "/upload-csv", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Map<String, Object>> uploadCsv(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Please select a CSV file to upload"));
        }
        int savedCount = productCsvService.importProductsFromCsv(file);
        return ResponseEntity.ok(Map.of(
                "message", "CSV uploaded successfully",
                "recordsSaved", savedCount
        ));
    }

    @PostMapping("/priority")
    public ResponseEntity<List<ProductEntity>> validate(@RequestBody ProductRequest productRequest){
        return ResponseEntity.ok(productService.getPriorityProducts(productRequest));
    }

    @GetMapping("/search")
    public ResponseEntity<?> searchProducts(@RequestParam("q") String query) {
        try {
            List<ProductEntity> results = productSearchService.searchByProductName(query);
            return ResponseEntity.ok(Map.of(
                    "count", results.size(),
                    "products", results
            ));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
        }
    }

    @GetMapping("/by-key")
    public ResponseEntity<?> getByCompleteProductName(@RequestParam("key") String key) {
        try {
            ProductEntity products = productService.getProductsByExactKey(key);
            if (null == products) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("message", "No product found with exact name: " + key));
            }
            return ResponseEntity.ok(Map.of(
                    "data", products
            ));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}

