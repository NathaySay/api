package com.demo.orders;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import com.demo.menu.MenuItem;

@Document(collection = "order_items")
public class OrderItem {
    @Id
    private Long id;

    @JsonIgnore
    @DBRef
    private Order order;

    @JsonIgnore
    @DBRef
    private MenuItem menuItem;

    private int quantity;

    private BigDecimal unitPrice;

    protected OrderItem() {}

    public OrderItem(MenuItem menuItem, int quantity, BigDecimal unitPrice) {
        this.menuItem = menuItem;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getMenuItemId() { return menuItem == null ? null : menuItem.getId(); }
    public int getQuantity() { return quantity; }
    public BigDecimal getUnitPrice() { return unitPrice; }
    void setOrder(Order order) { this.order = order; }
}
