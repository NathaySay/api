package com.demo.cart;

public record CartDto(Long id, Long userId, Long menuItemId, int quantity) {
    public static CartDto from(Cart cart) {
        return new CartDto(cart.getId(), cart.getUserId(), cart.getMenuItemId(), cart.getQuantity());
    }
}
