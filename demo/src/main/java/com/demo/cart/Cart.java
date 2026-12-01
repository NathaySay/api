package com.demo.cart;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.demo.menu.MenuItem;
import com.demo.user.UserProfile;

@Entity
@Table(name = "cart", uniqueConstraints = @UniqueConstraint(columnNames = { "user_id", "menu_item_id" }))
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private UserProfile user;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "menu_item_id", nullable = false)
    private MenuItem menuItem;

    @Column(nullable = false)
    private int quantity;

    protected Cart() {
    }

    public Cart(UserProfile user, MenuItem menuItem, int quantity) {
        this.user = user;
        this.menuItem = menuItem;
        this.quantity = quantity;
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() { return user == null ? null : user.getId(); }

    public Long getMenuItemId() { return menuItem == null ? null : menuItem.getId(); }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setUser(UserProfile user) { this.user = user; }

    public void setMenuItem(MenuItem menuItem) { this.menuItem = menuItem; }

    public void setId(Long Id) {
        this.id = Id;
    }

}
