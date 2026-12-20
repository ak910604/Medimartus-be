package com.medimartus.app.controller;

import com.medimartus.app.dto.cart.CartDtos.CartResponseDto;
import com.medimartus.app.dto.cart.CartDtos.CartUpdateRequestDto;
import com.medimartus.app.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @GetMapping
    public ResponseEntity<CartResponseDto> getCart(
            @RequestHeader("Authorization") String authorizationHeader) {
        return ResponseEntity.ok(cartService.getUserCart(authorizationHeader));
    }

    @PostMapping("/update")
    public ResponseEntity<CartResponseDto> updateCart(
            @RequestHeader("Authorization") String authorizationHeader,
            @RequestBody CartUpdateRequestDto request) {
        return ResponseEntity.ok(cartService.updateCart(authorizationHeader, request));
    }
}
