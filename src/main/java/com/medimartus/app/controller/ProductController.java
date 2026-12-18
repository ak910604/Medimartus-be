package com.medimartus.app.controller;

import com.medimartus.app.service.ProductCsvService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductCsvService productCsvService;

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
}

