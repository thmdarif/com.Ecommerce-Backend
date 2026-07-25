package com.ecommerce.service;

import com.ecommerce.dto.CartDto;

public interface CartService {
    CartDto getCartByUser(Long userId);
    CartDto addItemToCart(Long userId, Long productId, Integer quantity);
    CartDto updateCartItemQuantity(Long userId, Long cartItemId, Integer quantity);
    void removeItemFromCart(Long userId, Long cartItemId);
    void clearCart(Long userId);
}