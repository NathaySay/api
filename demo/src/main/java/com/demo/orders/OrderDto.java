package com.demo.orders;

import java.math.BigDecimal;
import java.util.List;

public record OrderDto(Long orderId, Long userId, Order.OrderStatus orderStatus,
        BigDecimal totalAmount, List<OrderItemDto> items) {
    public record OrderItemDto(Long id, Long menuItemId, int quantity, BigDecimal unitPrice) {}

    public static OrderDto from(Order order) {
        List<OrderItemDto> items = order.getItems().stream()
                .map(item -> new OrderItemDto(item.getId(), item.getMenuItemId(), item.getQuantity(), item.getUnitPrice()))
                .toList();
        return new OrderDto(order.getOrderId(), order.getUserId(), order.getOrderStatus(), order.getTotalAmount(), items);
    }
}
