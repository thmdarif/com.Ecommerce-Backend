package com.ecommerce.controller;

import com.ecommerce.dto.OrderDto;
import com.ecommerce.model.OrderStatus;
import com.ecommerce.service.OrderService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    private Long getUserId(Authentication authentication) {
        // In a real app, extract from custom principal
        // For now, return 1L (admin user) or get from database using email
        return 1L;
    }

    // 1️⃣ PLACE ORDER (Authenticated user)
    @PostMapping
    public ResponseEntity<OrderDto> placeOrder(@RequestParam String shippingAddress,
                                               @RequestParam String paymentMethod,
                                               Authentication authentication) {
        Long userId = getUserId(authentication);
        return ResponseEntity.ok(orderService.placeOrder(userId, shippingAddress, paymentMethod));
    }

    // 2️⃣ GET MY ORDERS (Authenticated user)
    @GetMapping("/my-orders")
    public ResponseEntity<Page<OrderDto>> getMyOrders(Pageable pageable, Authentication authentication) {
        Long userId = getUserId(authentication);
        return ResponseEntity.ok(orderService.getOrdersByUser(userId, pageable));
    }

    // 3️⃣ GET ORDER BY ID (Authenticated user)
    @GetMapping("/{orderId}")
    public ResponseEntity<OrderDto> getOrderById(@PathVariable Long orderId) {
        return ResponseEntity.ok(orderService.getOrderById(orderId));
    }

    // 4️⃣ UPDATE ORDER STATUS (Admin only)
    @PutMapping("/{orderId}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<OrderDto> updateOrderStatus(@PathVariable Long orderId,
                                                      @RequestParam OrderStatus status) {
        return ResponseEntity.ok(orderService.updateOrderStatus(orderId, status));
    }

    // 5️⃣ CANCEL ORDER (Authenticated user)
    @PutMapping("/{orderId}/cancel")
    public ResponseEntity<?> cancelOrder(@PathVariable Long orderId, Authentication authentication) {
        orderService.cancelOrder(orderId);
        return ResponseEntity.ok("Order cancelled");
    }

    // 6️⃣ GET ALL ORDERS (Admin only)
    @GetMapping("/admin/all")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Page<OrderDto>> getAllOrders(Pageable pageable) {
        return ResponseEntity.ok(orderService.getAllOrders(pageable));
    }

    // 7️⃣ GET ORDERS BY STATUS (Admin only)
    @GetMapping("/admin/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Page<OrderDto>> getOrdersByStatus(@RequestParam OrderStatus status,
                                                            Pageable pageable) {
        return ResponseEntity.ok(orderService.getOrdersByStatus(status, pageable));
    }
}