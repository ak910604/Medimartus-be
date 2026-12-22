package com.medimartus.app.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "brands")
public class BrandEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "brand_id")
    private Integer brandId;

    @Column(name = "brand_key", nullable = false)
    private String brandKey;

    @Column(name = "brand_value", nullable = false)
    private String brandValue;

    @Column(name = "top_brand")
    private boolean topBrand;
}
