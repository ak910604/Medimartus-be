package com.medimartus.app.dto.wishlists;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

public record WishlistResponseDto(
        List<WishlistItemDto> items
) {
}

