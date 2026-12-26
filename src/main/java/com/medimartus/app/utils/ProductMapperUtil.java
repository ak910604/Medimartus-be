package com.medimartus.app.utils;

import com.medimartus.app.dto.product.ProductDto;
import com.medimartus.app.entity.ProductEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;

@Component
public class ProductMapperUtil {

    private static final String DEFAULT_IMAGE =
            "https://images.unsplash.com/photo-1584308666744-24d5c474f2ae?w=600&q=80";

    public ProductDto toDto(ProductEntity entity) {
        return new ProductDto(
                entity.getProductId(),
                entity.getProductName(),
                entity.getPackSize(),
                buildDescription(entity),
                entity.getPackType(),
                entity.getSellingPrice(),
                entity.getMrp(),
                0,
                0,
                DEFAULT_IMAGE
        );
    }

    public List<ProductDto> toDtoList(List<ProductEntity> entities) {
        return Objects.requireNonNullElse(entities, List.<ProductEntity>of())
                .stream()
                .map(this::toDto)
                .toList();
    }

    private String buildDescription(ProductEntity entity) {
//        if (entity.getShortDescription() != null && !entity.getShortDescription().isBlank()) {
            return entity.getShortDescription();
//        }
//        String pack = entity.getPackSize() != null ? entity.getPackSize() : "standard";
//        return "A daily wellness option in a practical " + pack
//                + " pack. Check the product packaging for complete ingredient, usage, and safety information.";
    }
}
