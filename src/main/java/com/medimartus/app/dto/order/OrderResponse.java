package com.medimartus.app.dto.order;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record OrderResponse(
        Integer orderId,
        String orderCode,
        Integer userId,
        BigDecimal totalAmount,
        String status,
        LocalDateTime orderDate,
        List<OrderItemResponse> items
) {
    public record OrderItemResponse(
            Integer orderItemId,
            Integer productId,
            String productName,
            Integer quantity,
            BigDecimal unitPrice,
            BigDecimal subtotal
    ) {}
}
