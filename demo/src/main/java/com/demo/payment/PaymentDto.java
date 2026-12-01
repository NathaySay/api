package com.demo.payment;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PaymentDto(Long paymentId, Long orderId, Long userId, BigDecimal totalAmount,
        Payment.PaymentMethod paymentMethod, Payment.PaymentStatus paymentStatus,
        String transactionId, LocalDateTime paidAt) {
    public static PaymentDto from(Payment payment) {
        return new PaymentDto(payment.getPaymentId(), payment.getOrderId(), payment.getUserId(), payment.getTotalAmount(),
                payment.getPaymentMethod(), payment.getPaymentStatus(), payment.getTransactionId(), payment.getPaidAt());
    }
}
