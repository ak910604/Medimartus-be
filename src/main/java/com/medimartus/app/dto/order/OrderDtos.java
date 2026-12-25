package com.medimartus.app.dto.order;

import java.math.BigDecimal;
import java.util.List;

public class OrderDtos {

    public record OrderListResponseDto(
            List<OrderSummaryDto> data
    ) {}

    public record OrderSummaryDto(
            String id,
            String date,
            List<String> items,
            List<Integer> productIds,
            BigDecimal total,
            String status
    ) {}
}
