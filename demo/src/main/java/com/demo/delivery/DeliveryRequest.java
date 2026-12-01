package com.demo.delivery;

import java.time.LocalDateTime;

import com.demo.delivery.Delivery.DeliveryStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/**
 * DeliveryRequest
 */
public record DeliveryRequest(
        @NotNull @Positive Long deliveryId,
        @NotNull @NotBlank @Size(max = 100) String address,
        @NotNull DeliveryStatus deliveryStatus,
        @PastOrPresent LocalDateTime assignedAt,
        @PastOrPresent LocalDateTime pickedUpAt,
        @PastOrPresent LocalDateTime deliveredAt

) {}
