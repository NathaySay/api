package com.demo.menu;

import java.math.BigDecimal;

public record MenuItemDto(Long id, Long restaurantId, String name, String description,
        String category, BigDecimal price, boolean available) {
    public static MenuItemDto from(MenuItem item) {
        return new MenuItemDto(item.getId(), item.getRestaurantId(), item.getName(), item.getDescription(),
                item.getCategory(), item.getPrice(), item.isAvailable());
    }
}
