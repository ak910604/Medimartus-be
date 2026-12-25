package com.medimartus.app.controller;

import com.medimartus.app.dto.order.CreateOrderRequest;
import com.medimartus.app.dto.order.OrderDtos.OrderListResponseDto;
import com.medimartus.app.dto.order.OrderResponse;
import com.medimartus.app.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;
    @GetMapping
    public ResponseEntity<OrderListResponseDto> getOrders(
            @RequestHeader("Authorization") String authorizationHeader) {
        return ResponseEntity.ok(orderService.getUserOrders(authorizationHeader));
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> placeOrder(
            @Valid @RequestBody CreateOrderRequest request,
            Authentication authentication) {

        Integer userId = Integer.parseInt(authentication.getName());
        try {
            OrderResponse createdOrder = orderService.createOrder(userId, request);
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "message", "Order placed successfully",
                    "data", createdOrder
            ));
        } catch (IllegalArgumentException | IllegalStateException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
                    "error", ex.getMessage()
            ));
        }
    }
}
