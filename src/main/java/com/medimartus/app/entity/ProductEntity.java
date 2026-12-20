package com.medimartus.app.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.opencsv.bean.CsvBindByName;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "products")
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id", nullable = false)
    @JsonIgnore
    private Integer productId;

    @CsvBindByName(column = "brand_name")
    @Column(name = "brand_name")
    private String brandName;

    @CsvBindByName(column = "category")
    @Column(name = "category")
    private String category;

    @CsvBindByName(column = "body_part")
    @Column(name = "body_part")
    private String bodyPart;

    @CsvBindByName(column = "heath_issue")
    @Column(name = "heath_issue")
    private String heathIssue;

    @CsvBindByName(column = "priority")
    @Column(name = "priority")
    private Integer priority;

    @CsvBindByName(column = "product_name")
    @Column(name = "product_name")
    private String productName;

    @CsvBindByName(column = "short_description")
    @Column(name = "short_description", columnDefinition = "TEXT")
    private String shortDescription;

    @CsvBindByName(column = "long_description")
    @Column(name = "long_description", columnDefinition = "TEXT")
    private String longDescription;

    @CsvBindByName(column = "ingredients")
    @Column(name = "ingredients", columnDefinition = "TEXT")
    private String ingredients;

    @CsvBindByName(column = "mrp")
    @Column(name = "mrp", precision = 10, scale = 2)
    private BigDecimal mrp;

    @CsvBindByName(column = "selling_price")
    @Column(name = "selling_price", precision = 10, scale = 2)
    private BigDecimal sellingPrice;

    @CsvBindByName(column = "expected_delivery_days")
    @Column(name = "expected_delivery_days")
    private Integer expectedDeliveryDays;

    @CsvBindByName(column = "product_details")
    @Column(name = "product_details", columnDefinition = "TEXT")
    private String productDetails;

    @CsvBindByName(column = "product_key")
    @Column(name = "product_key", columnDefinition = "TEXT", unique = true, nullable = false)
    private String productKey;

    @CsvBindByName(column = "sku")
    @Column(name = "sku")
    private String sku;

    @CsvBindByName(column = "pack_size")
    @Column(name = "pack_size")
    private String packSize;

    @CsvBindByName(column = "multiple_pack_size")
    @Column(name = "multiple_pack_size")
    private String multiplePackSize;

    @CsvBindByName(column = "pack_type")
    @Column(name = "pack_type")
    private String packType;

    @CsvBindByName(column = "common_health_issue")
    @Column(name = "common_health_issue")
    private String commonHealthIssue;

    @JsonIgnore
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @JsonIgnore
    @UpdateTimestamp
    @Column(name = "updated_at", updatable = false)
    private LocalDateTime updatedAt;
    // Keep your existing no-arg constructor, getters, and setters
}
