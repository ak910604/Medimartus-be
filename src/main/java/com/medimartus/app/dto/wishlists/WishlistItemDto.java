package com.medimartus.app.dto.wishlists;

import java.math.BigDecimal;

public record WishlistItemDto(
        Integer id,
        String name,
        String detail,
        BigDecimal price,
        BigDecimal mrp,
        String image
) {}