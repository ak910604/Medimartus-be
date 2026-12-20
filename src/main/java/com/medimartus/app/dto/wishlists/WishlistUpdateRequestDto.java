package com.medimartus.app.dto.wishlists;

import java.math.BigDecimal;

public record WishlistUpdateRequestDto(
        String operation,
        ProductPayloadDto product
) {
    public record ProductPayloadDto(
            Integer id,
            String name,
            String detail,
            BigDecimal price,
            BigDecimal mrp,
            String image
    ) {}
}
