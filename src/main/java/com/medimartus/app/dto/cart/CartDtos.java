package com.medimartus.app.dto.cart;

import java.math.BigDecimal;
import java.util.List;

public class CartDtos {

    public record CartResponseDto(
            List<CartItemDto> items
    ) {}

    public record CartItemDto(
            Integer id,
            String name,
            String detail,
            BigDecimal price,
            BigDecimal mrp,
            Integer quantity,
            String image
    ) {}

    public record CartUpdateRequestDto(
            String operation,
            Integer id,
            Integer quantity,
            ProductPayloadDto product
    ) {}

    public record ProductPayloadDto(
            Integer id,
            String name,
            String detail,
            BigDecimal price,
            BigDecimal mrp,
            String image
    ) {}
}
