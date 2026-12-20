package com.medimartus.app.service;

import com.medimartus.app.dto.OrderDtos.OrderListResponseDto;
import com.medimartus.app.dto.OrderDtos.OrderSummaryDto;
import com.medimartus.app.entity.OrderEntity;
import com.medimartus.app.entity.OrderItemEntity;
import com.medimartus.app.repository.OrderRepository;
import com.medimartus.app.utils.JwtUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

@Service
public class OrderService {

    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH);

    private final OrderRepository orderRepository;
    private final JwtUtil jwtUtil;

    public OrderService(OrderRepository orderRepository, JwtUtil jwtUtil) {
        this.orderRepository = orderRepository;
        this.jwtUtil = jwtUtil;
    }

    @Transactional(readOnly = true)
    public OrderListResponseDto getUserOrders(String authHeader) {
        Integer userId = extractUserIdFromHeader(authHeader);

        List<OrderEntity> orders = orderRepository.findByUserIdWithItems(userId);

        List<OrderSummaryDto> data = orders.stream()
                .map(this::mapToSummaryDto)
                .toList();

        return new OrderListResponseDto(data);
    }

    private OrderSummaryDto mapToSummaryDto(OrderEntity order) {
        List<OrderItemEntity> orderItems = order.getOrderItems();

        List<String> itemNames = orderItems.stream()
                .map(OrderItemEntity::getProductName)
                .toList();

        List<Integer> productIds = orderItems.stream()
                .map(OrderItemEntity::getProductId)
                .toList();

        String formattedDate = order.getOrderDate() != null
                ? order.getOrderDate().format(DATE_FORMATTER)
                : "";

        return new OrderSummaryDto(
                order.getOrderCode(),
                formattedDate,
                itemNames,
                productIds,
                order.getTotalAmount(),
                order.getStatus()
        );
    }

    private Integer extractUserIdFromHeader(String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new IllegalArgumentException("Missing or invalid Authorization header");
        }
        return jwtUtil.extractUserId(authHeader.substring(7));
    }
}
