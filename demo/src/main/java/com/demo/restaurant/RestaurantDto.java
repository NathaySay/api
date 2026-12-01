package com.demo.restaurant;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record RestaurantDto(Long restaurantId, Long ownerId, String restaurantName, String ownerName,
        String description, String cuisineType, String contactNumber, String address, String city,
        BigDecimal rating, boolean open, String imageUrl, LocalDateTime createdAt) {
    public static RestaurantDto from(Restaurant restaurant) {
        return new RestaurantDto(restaurant.getRestaurantId(), restaurant.getOwnerId(), restaurant.getRestaurantName(),
                restaurant.getOwnerName(), restaurant.getDescription(), restaurant.getCuisineType(),
                restaurant.getContactNumber(), restaurant.getAddress(), restaurant.getCity(), restaurant.getRating(),
                restaurant.isOpen(), restaurant.getImageUrl(), restaurant.getCreatedAt());
    }
}
