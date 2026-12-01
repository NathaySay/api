package com.demo.menu;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Positive;

public record MenuItemRequest(
		@NotBlank @Size(max = 120) String name,
		@Size(max = 1000) String description,
		@NotBlank @Size(max = 60) String category,
		@NotNull @DecimalMin("0.01") @Digits(integer = 8, fraction = 2) BigDecimal price,
		@NotNull Boolean available,
		@NotNull @Positive Long restaurantId) {

	public MenuItem toEntity() {
		MenuItem item = new MenuItem();
		item.setName(name);
		item.setDescription(description);
		item.setCategory(category);
		item.setPrice(price);
		item.setAvailable(available);
		return item;
	}

	public void update(MenuItem item) {
		item.setName(name);
		item.setDescription(description);
		item.setCategory(category);
		item.setPrice(price);
		item.setAvailable(available);
	}
}
