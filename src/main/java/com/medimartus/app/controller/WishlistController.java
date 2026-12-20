package com.medimartus.app.controller;

import com.medimartus.app.dto.wishlists.WishlistResponseDto;
import com.medimartus.app.dto.wishlists.WishlistUpdateRequestDto;
import com.medimartus.app.service.WishlistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/wishlist")
public class WishlistController {

    @Autowired
    private WishlistService wishlistService;

    @GetMapping
    public ResponseEntity<WishlistResponseDto> getWishlist(
            @RequestHeader("Authorization") String authorizationHeader) {
        return ResponseEntity.ok(wishlistService.getUserWishlist(authorizationHeader));
    }

    @PostMapping("/update")
    public ResponseEntity<WishlistResponseDto> updateWishlist(
            @RequestHeader("Authorization") String authorizationHeader,
            @RequestBody WishlistUpdateRequestDto request) {
        return ResponseEntity.ok(wishlistService.updateWishlist(authorizationHeader, request));
    }
}
