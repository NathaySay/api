package com.demo.restaurant;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record RestaurantRequest(
        @NotBlank @Size(max = 100) String restaurantName,
        @NotNull @Positive Long ownerId,
        @NotBlank @Size(max = 150) String ownerName,
        @NotBlank @Size(max = 300) String description,
        @NotBlank @Size(max = 100) String cuisineType,
        @NotBlank @Size(max = 20) String contactNumber,
        @NotBlank @Size(max = 255) String address,
        @NotBlank @Size(max = 100) String city) {

    public Restaurant toEntity() {
        Restaurant restaurant = new Restaurant();
        update(restaurant);
        return restaurant;
    }

    public void update(Restaurant restaurant) {
        restaurant.setRestaurantName(restaurantName);
        restaurant.setOwnerName(ownerName);
        restaurant.setDescription(description);
        restaurant.setCuisineType(cuisineType);
        restaurant.setContactNumber(contactNumber);
        restaurant.setAddress(address);
        restaurant.setCity(city);
    }
}
  