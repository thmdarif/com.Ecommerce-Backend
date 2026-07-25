package com.ecommerce.service;

import com.ecommerce.dto.OrderDto;
import com.ecommerce.model.OrderStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OrderService {
    OrderDto placeOrder(Long userId, String shippingAddress, String paymentMethod);
    Page<OrderDto> getOrdersByUser(Long userId, Pageable pageable);
    OrderDto getOrderById(Long orderId);
    OrderDto updateOrderStatus(Long orderId, OrderStatus status);
    void cancelOrder(Long orderId);
    Page<OrderDto> getAllOrders(Pageable pageable);
    Page<OrderDto> getOrdersByStatus(OrderStatus status, Pageable pageable);
}