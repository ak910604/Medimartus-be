package com.medimartus.app.service;

import com.medimartus.app.entity.ProductEntity;
import com.medimartus.app.repository.ProductRepository;
import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Service
public class ProductCsvService {

    private final ProductRepository productRepository;

    public ProductCsvService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Transactional
    public int importProductsFromCsv(MultipartFile file) {
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8))) {

            CsvToBean<ProductEntity> csvToBean = new CsvToBeanBuilder<ProductEntity>(reader)
                    .withType(ProductEntity.class)
                    .withIgnoreLeadingWhiteSpace(true)
                    .withIgnoreEmptyLine(true)
                    .build();

            List<ProductEntity> products = csvToBean.parse();
            productRepository.saveAll(products);

            return products.size();

        } catch (Exception e) {
            throw new IllegalArgumentException("Failed to parse and save CSV file: " + e.getMessage(), e);
        }
    }
}

