package com.medimartus.app.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "product_category")
public class ProductCategoryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "category_id")
    private Integer categoryId;

    @Column(name = "category_key", nullable = false)
    private String categoryKey;

    @Column(name = "category_value", nullable = false)
    private String categoryValue;

    @Column(name = "category_icon", nullable = false)
    private String categoryIcon;

    @Column(name = "top_category")
    private boolean topCategory;
}
