package com.medimartus.app.service;

import com.medimartus.app.dto.cart.CartDtos;
import com.medimartus.app.entity.CartItemEntity;
import com.medimartus.app.entity.ProductEntity;
import com.medimartus.app.repository.CartRepository;
import com.medimartus.app.repository.ProductRepository;
import com.medimartus.app.utils.JwtUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final JwtUtil jwtUtil;

    public CartService(
            CartRepository cartRepository,
            ProductRepository productRepository,
            JwtUtil jwtUtil) {
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
        this.jwtUtil = jwtUtil;
    }

    @Transactional(readOnly = true)
    public CartDtos.CartResponseDto getUserCart(String authHeader) {
        Integer userId = extractUserIdFromHeader(authHeader);
        return fetchCartResponse(userId);
    }

    @Transactional
    public CartDtos.CartResponseDto updateCart(String authHeader, CartDtos.CartUpdateRequestDto request) {
        Integer userId = extractUserIdFromHeader(authHeader);

        if (request == null || request.operation() == null) {
            throw new IllegalArgumentException("Operation is required (add, remove, changeQuantity, clear)");
        }

        String operation = request.operation().trim();

        switch (operation) {
            case "add" -> handleAdd(userId, request);
            case "remove" -> {
                Integer productId = resolveProductId(request);
                cartRepository.deleteByUserIdAndProductId(userId, productId);
            }
            case "changeQuantity" -> handleChangeQuantity(userId, request);
            case "clear" -> cartRepository.deleteAllByUserId(userId);
            default -> throw new IllegalArgumentException("Unsupported cart operation: " + request.operation());
        }

        return fetchCartResponse(userId);
    }

    private void handleAdd(Integer userId, CartDtos.CartUpdateRequestDto request) {
        Integer productId = resolveProductId(request);
        int addQty = (request.quantity() != null && request.quantity() > 0) ? request.quantity() : 1;

        CartItemEntity cartItem = cartRepository.findByUserIdAndProduct_ProductId(userId, productId)
                .orElse(null);

        if (cartItem != null) {
            cartItem.setQuantity(cartItem.getQuantity() + addQty);
            cartRepository.save(cartItem);
        } else {
            ProductEntity product = productRepository.findById(productId)
                    .orElseThrow(() -> new IllegalArgumentException("Product not found with id: " + productId));

            CartItemEntity newItem = new CartItemEntity();
            newItem.setUserId(userId);
            newItem.setProduct(product);
            newItem.setQuantity(addQty);
            cartRepository.save(newItem);
        }
    }

    private void handleChangeQuantity(Integer userId, CartDtos.CartUpdateRequestDto request) {
        Integer productId = resolveProductId(request);

        if (request.quantity() == null) {
            throw new IllegalArgumentException("Quantity is required for changeQuantity operation");
        }

        if (request.quantity() <= 0) {
            cartRepository.deleteByUserIdAndProductId(userId, productId);
            return;
        }

        CartItemEntity cartItem = cartRepository.findByUserIdAndProduct_ProductId(userId, productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found in cart with id: " + productId));

        cartItem.setQuantity(request.quantity());
        cartRepository.save(cartItem);
    }

    private Integer resolveProductId(CartDtos.CartUpdateRequestDto request) {
        if (request.id() != null) {
            return request.id();
        }
        if (request.product() != null && request.product().id() != null) {
            return request.product().id();
        }
        throw new IllegalArgumentException("Product id is required for this operation");
    }

    private Integer extractUserIdFromHeader(String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new IllegalArgumentException("Missing or invalid Authorization header");
        }
        String token = authHeader.substring(7);
        return jwtUtil.extractUserId(token);
    }

    private CartDtos.CartResponseDto fetchCartResponse(Integer userId) {
        List<CartItemEntity> cartEntities = cartRepository.findByUserIdWithProduct(userId);

        List<CartDtos.CartItemDto> items = cartEntities.stream()
                .map(c -> {
                    ProductEntity product = c.getProduct();
                    return new CartDtos.CartItemDto(
                            product.getProductId(),
                            product.getProductName(),
                            product.getShortDescription(),
                            product.getSellingPrice(),
                            product.getMrp(),
                            c.getQuantity(),
                            "product.getImage()"
                    );
                })
                .toList();
        return new CartDtos.CartResponseDto(items);
    }
}
