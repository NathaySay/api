package com.demo.cart;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/**
 * CartRequest
 */
public record CartRequest(@NotNull @Positive Long userId, @NotNull @Positive Long menuItemId,
        @Positive int quantity) {

    public Cart toEntity() {
        Cart cart = new Cart();
        cart.setQuantity(quantity);
        return cart;
    }

    public void update(Cart cart) {
        cart.setQuantity(quantity);
    }

}
