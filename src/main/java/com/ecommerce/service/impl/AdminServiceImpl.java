


package com.ecommerce.service.impl;
import com.ecommerce.model.ProductStatus;
import com.ecommerce.dto.DashboardStatsDto;
import com.ecommerce.dto.ProductDto;
import com.ecommerce.model.Order;
import com.ecommerce.model.OrderStatus;
import com.ecommerce.model.Product;
import com.ecommerce.repository.OrderRepository;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.repository.UserRepository;
import com.ecommerce.service.AdminService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class AdminServiceImpl implements AdminService {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public AdminServiceImpl(UserRepository userRepository,
                            ProductRepository productRepository,
                            OrderRepository orderRepository) {
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    @Override
    public DashboardStatsDto getDashboardStats() {
        DashboardStatsDto stats = new DashboardStatsDto();

        // Basic counts
        stats.setTotalCustomers(userRepository.count());
        stats.setTotalProducts(
                productRepository.countByStatus(ProductStatus.ACTIVE)
        );
        stats.setTotalOrders(orderRepository.count());
        stats.setPendingOrders(orderRepository.countByStatus(OrderStatus.PENDING));
        stats.setDeliveredOrders(orderRepository.countByStatus(OrderStatus.DELIVERED));

        // Total Revenue from delivered orders
        BigDecimal revenue = orderRepository.findAll().stream()
                .filter(o -> o.getStatus() == OrderStatus.DELIVERED)
                .map(Order::getGrandTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        stats.setTotalRevenue(revenue);

        // ✅ Real Monthly Sales – group delivered orders by month
        Map<String, BigDecimal> monthlySales = new LinkedHashMap<>();
        orderRepository.findAll().stream()
                .filter(o -> o.getStatus() == OrderStatus.DELIVERED)
                .forEach(o -> {
                    // Get the month abbreviation (e.g., "Jan", "Feb")
                    String month = o.getOrderDate().toInstant()
                            .atZone(ZoneId.systemDefault())
                            .format(DateTimeFormatter.ofPattern("MMM"));
                    monthlySales.merge(month, o.getGrandTotal(), BigDecimal::add);
                });
        stats.setMonthlySales(monthlySales);

        // Low stock products (threshold 10)
        List<Product> lowStock = productRepository.findByAvailableQuantityLessThan(10);
        stats.setLowStockProducts(lowStock.stream()
                .map(p -> {
                    ProductDto dto = new ProductDto();
                    dto.setId(p.getId());
                    dto.setName(p.getName());
                    dto.setAvailableQuantity(p.getAvailableQuantity());
                    return dto;
                }).collect(Collectors.toList()));

        return stats;
    }
}

