package com.demo.orders;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record OrderRequest(
        @NotNull @Positive Long userId,
        @NotNull Order.OrderStatus status,
        @NotEmpty List<@Valid OrderItemRequest> items) {

    public record OrderItemRequest(
            @NotNull @Positive Long menuItemId,
            @Positive int quantity) {}
}
