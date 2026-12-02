package com.demo.orders;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import com.demo.user.UserProfile;
import com.fasterxml.jackson.annotation.JsonIgnore;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "orders")
public class Order {
    public enum OrderStatus {
        PENDING, CONFIRMED, PREPARING, COMPLETED, CANCELLED
    }

    @Id
    private Long orderId;

    @JsonIgnore
    @DBRef
    private UserProfile user;

    private OrderStatus orderStatus = OrderStatus.PENDING;

    private List<OrderItem> items = new ArrayList<>();

    public Order() {
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Long getUserId() {
        return user == null ? null : user.getId();
    }

    @JsonIgnore
    public UserProfile getUser() {
        return user;
    }

    public void setUser(UserProfile user) {
        this.user = user;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public BigDecimal getTotalAmount() {
        return items.stream()
                .map(item -> item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void setItems(List<OrderItem> items) {
        this.items.clear();
        if (items != null)
            items.forEach(this::addItem);
    }

    public void addItem(OrderItem item) {
        item.setOrder(this);
        items.add(item);
    }
}
