package com.medimartus.app.dto.product;

import java.math.BigDecimal;

public record ProductDto(
        Integer id,
        String name,
        String detail,
        String description,
        String productType,
        BigDecimal price,
        BigDecimal mrp,
        int rating,
        Integer reviewCount,
        String image
) {
}


