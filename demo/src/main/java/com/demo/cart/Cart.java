package com.demo.cart;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.demo.menu.MenuItem;
import com.demo.user.UserProfile;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "carts")
public class Cart {
    @Id
    private Long id;

    @JsonIgnore
    @DBRef
    private UserProfile user;

    @JsonIgnore
    @DBRef
    private MenuItem menuItem;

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
