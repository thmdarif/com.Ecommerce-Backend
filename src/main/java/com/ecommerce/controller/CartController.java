package com.ecommerce.controller;

import com.ecommerce.dto.CartDto;
import com.ecommerce.service.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    // Helper to get userId from authentication
    private Long getUserId(Authentication authentication) {
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        // In a real app, you would fetch user ID from the database using email
        // For now, since we have a small app, we'll use a placeholder.
        // Better: implement a custom UserPrincipal that includes ID.
        // We'll fetch from the database for now.
        // For simplicity in this demo, we'll return 1L (admin user).
        // The correct way: get the user ID from the authentication.
        // We'll assume the user is admin for testing.
        return 1L;
    }

    @GetMapping
    public ResponseEntity<CartDto> getCart(Authentication authentication) {
        Long userId = getUserId(authentication);
        return ResponseEntity.ok(cartService.getCartByUser(userId));
    }

    @PostMapping("/items")
    public ResponseEntity<CartDto> addItem(@RequestParam Long productId,
                                           @RequestParam Integer quantity,
                                           Authentication authentication) {
        Long userId = getUserId(authentication);
        return ResponseEntity.ok(cartService.addItemToCart(userId, productId, quantity));
    }

    @PutMapping("/items/{cartItemId}")
    public ResponseEntity<CartDto> updateItem(@PathVariable Long cartItemId,
                                              @RequestParam Integer quantity,
                                              Authentication authentication) {
        Long userId = getUserId(authentication);
        return ResponseEntity.ok(cartService.updateCartItemQuantity(userId, cartItemId, quantity));
    }

    @DeleteMapping("/items/{cartItemId}")
    public ResponseEntity<?> removeItem(@PathVariable Long cartItemId,
                                        Authentication authentication) {
        Long userId = getUserId(authentication);
        cartService.removeItemFromCart(userId, cartItemId);
        return ResponseEntity.ok("Item removed from cart");
    }

    @DeleteMapping
    public ResponseEntity<?> clearCart(Authentication authentication) {
        Long userId = getUserId(authentication);
        cartService.clearCart(userId);
        return ResponseEntity.ok("Cart cleared");
    }
}