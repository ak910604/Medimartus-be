package com.medimartus.app.controller;

import com.medimartus.app.dto.OrderDtos.OrderListResponseDto;
import com.medimartus.app.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping
    public ResponseEntity<OrderListResponseDto> getOrders(
            @RequestHeader("Authorization") String authorizationHeader) {
        return ResponseEntity.ok(orderService.getUserOrders(authorizationHeader));
    }
}
