package com.demo.delivery;

import java.time.LocalDateTime;

import com.demo.delivery.Delivery.DeliveryStatus;

public record DeliveryDto(Long id, String address, DeliveryStatus deliveryStatus,
        LocalDateTime assignedAt, LocalDateTime pickedUpAt, LocalDateTime deliveredAt) {
    public static DeliveryDto from(Delivery delivery) {
        return new DeliveryDto(delivery.getDeliveryId(), delivery.getAddress(), delivery.getDeliveryStatus(),
                delivery.getAssignedAt(), delivery.getPickedUpAt(), delivery.getDeliveredAt());
    }
}
