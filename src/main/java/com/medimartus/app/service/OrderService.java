package com.medimartus.app.service;

import com.medimartus.app.dto.order.CreateOrderRequest;
import com.medimartus.app.dto.order.OrderDtos.OrderListResponseDto;
import com.medimartus.app.dto.order.OrderDtos.OrderSummaryDto;
import com.medimartus.app.dto.order.OrderResponse;
import com.medimartus.app.entity.OrderEntity;
import com.medimartus.app.entity.OrderItemEntity;
import com.medimartus.app.entity.ProductEntity;
import com.medimartus.app.repository.OrderRepository;
import com.medimartus.app.repository.ProductRepository;
import com.medimartus.app.utils.JwtUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH);

    private final OrderRepository orderRepository;
    private final JwtUtil jwtUtil;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository, JwtUtil jwtUtil, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.jwtUtil = jwtUtil;
        this.productRepository = productRepository;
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

    @Transactional
    public OrderResponse createOrder(Integer userId, CreateOrderRequest request) {
        // 1. Collect all unique product IDs from the request
        List<Integer> productIds = request.items().stream()
                .map(CreateOrderRequest.OrderItemRequest::productId)
                .distinct()
                .toList();

        // 2. Fetch all products in a single DB query and map by productId
        Map<Integer, ProductEntity> productMap = productRepository.findAllById(productIds)
                .stream()
                .collect(Collectors.toMap(ProductEntity::getProductId, Function.identity()));

        // 3. Build the OrderEntity using server-side product data
        OrderEntity order = new OrderEntity();
        order.setUserId(userId);
        order.setOrderCode(generateUniqueOrderCode());
        order.setStatus("Placed");

        BigDecimal totalAmount = BigDecimal.ZERO;

        for (CreateOrderRequest.OrderItemRequest itemReq : request.items()) {
            ProductEntity product = productMap.get(itemReq.productId());
            if (product == null) {
                throw new IllegalArgumentException("Product not found with ID: " + itemReq.productId());
            }

            // Use authoritative price and name from the products table
            BigDecimal serverUnitPrice = product.getSellingPrice();
            if (serverUnitPrice == null || serverUnitPrice.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalStateException("Invalid price configured for product ID: " + itemReq.productId());
            }

            OrderItemEntity item = new OrderItemEntity();
            item.setProductId(product.getProductId());
            item.setProductName(product.getProductName());
            item.setQuantity(itemReq.quantity());
            item.setUnitPrice(serverUnitPrice);

            order.addOrderItem(item);

            BigDecimal itemSubtotal = serverUnitPrice
                    .multiply(BigDecimal.valueOf(itemReq.quantity()));
            totalAmount = totalAmount.add(itemSubtotal);
        }

        order.setTotalAmount(totalAmount);
        OrderEntity savedOrder = orderRepository.save(order);

        return mapToResponse(savedOrder);
    }

    private String generateUniqueOrderCode() {
        String code;
        do {
            int randomNum = ThreadLocalRandom.current().nextInt(10000, 99999);
            code = "MM-" + randomNum;
        } while (orderRepository.findByOrderCode(code).isPresent());
        return code;
    }

    private OrderResponse mapToResponse(OrderEntity order) {
        List<OrderResponse.OrderItemResponse> itemResponses = order.getOrderItems().stream()
                .map(item -> new OrderResponse.OrderItemResponse(
                        item.getOrderItemId(),
                        item.getProductId(),
                        item.getProductName(),
                        item.getQuantity(),
                        item.getUnitPrice(),
                        item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity()))
                ))
                .toList();

        return new OrderResponse(
                order.getOrderId(),
                order.getOrderCode(),
                order.getUserId(),
                order.getTotalAmount(),
                order.getStatus(),
                order.getOrderDate(),
                itemResponses
        );
    }
}
