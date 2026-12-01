package com.demo.payment;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record PaymentRequest(
        @NotNull @Positive Long orderId,
        @NotNull Payment.PaymentMethod paymentMethod,
        @NotNull Payment.PaymentStatus paymentStatus,
        @Size(max = 100) String transactionId,
        @PastOrPresent LocalDateTime paidAt) {}
