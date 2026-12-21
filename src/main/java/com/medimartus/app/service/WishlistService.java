package com.medimartus.app.service;

import com.medimartus.app.dto.wishlists.WishlistItemDto;
import com.medimartus.app.dto.wishlists.WishlistResponseDto;
import com.medimartus.app.dto.wishlists.WishlistUpdateRequestDto;
import com.medimartus.app.entity.ProductEntity;
import com.medimartus.app.entity.UserEntity;
import com.medimartus.app.entity.WishlistEntity;
import com.medimartus.app.repository.ProductRepository;
import com.medimartus.app.repository.UserRepository;
import com.medimartus.app.repository.WishlistRepository;
import com.medimartus.app.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class WishlistService {

    @Autowired
    private WishlistRepository wishlistRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private UserRepository userRepository;

    @Transactional(readOnly = true)
    public WishlistResponseDto getUserWishlist(String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new IllegalArgumentException("Missing or invalid Authorization header");
        }

        String token = authHeader.substring(7);
        Integer userId = extractUserIdFromHeader(authHeader);

        List<WishlistEntity> wishlistEntities = wishlistRepository.findByUserId(userId);

        List<WishlistItemDto> items = new ArrayList<>();
                wishlistEntities
                .forEach(w -> {
                    ProductEntity product = w.getProduct();
                    items.add(new WishlistItemDto(
                            product.getProductId(),
                            product.getProductName(),
                            product.getShortDescription(),
                            product.getSellingPrice(),
                            product.getMrp(),
                            "product image"
                    ));
                });

        return new WishlistResponseDto(items);
    }

    @Transactional
    public WishlistResponseDto updateWishlist(String authHeader, WishlistUpdateRequestDto request) {
        Integer userId = extractUserIdFromHeader(authHeader);

        if (request == null || request.operation() == null) {
            throw new IllegalArgumentException("Operation is required (add, delete, clear)");
        }

        String operation = request.operation().trim().toLowerCase();

        switch (operation) {
            case "add" -> {
                Integer productId = validateAndGetProductId(request);
                boolean alreadyExists = wishlistRepository.existsByUserIdAndProduct(userId, productId);

                if (!alreadyExists) {
                    ProductEntity product = productRepository.findById(productId)
                            .orElseThrow(() -> new IllegalArgumentException("Product not found with id: " + productId));
                    UserEntity userEntity = userRepository.findById(userId)
                            .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + userId));

                    WishlistEntity wishlist = new WishlistEntity();
                    wishlist.setUser(userEntity);
                    wishlist.setProduct(product);
                    wishlistRepository.save(wishlist);
                }
            }
            case "delete" -> {
                Integer productId = validateAndGetProductId(request);
                wishlistRepository.deleteByUserIdAndProduct(userId, productId);
            }
            case "clear" -> {
                wishlistRepository.deleteAllByUserId(userId);
            }
            default -> throw new IllegalArgumentException("Unsupported operation: " + request.operation());
        }

        return fetchWishlistResponse(userId);
    }

    private Integer validateAndGetProductId(WishlistUpdateRequestDto request) {
        if (request.product() == null || request.product().id() == null) {
            throw new IllegalArgumentException("Product id is required for this operation");
        }
        return request.product().id();
    }

    private Integer extractUserIdFromHeader(String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new IllegalArgumentException("Missing or invalid Authorization header");
        }
        String token = authHeader.substring(7);
        return jwtUtil.extractUserId(token);
    }

    private WishlistResponseDto fetchWishlistResponse(Integer userId) {
        List<WishlistEntity> wishlistEntities = wishlistRepository.findByUserId(userId);

        List<WishlistItemDto> items = new ArrayList<>();
        wishlistEntities
                .forEach(w -> {
                    ProductEntity product = w.getProduct();
                    items.add(new WishlistItemDto(
                            product.getProductId(),
                            product.getProductName(),
                            product.getShortDescription(),
                            product.getSellingPrice(),
                            product.getMrp(),
                            "product image"
                    ));
                });

        return new WishlistResponseDto(items);
    }
}

