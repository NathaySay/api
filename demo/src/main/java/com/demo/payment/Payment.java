package com.demo.payment;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.demo.orders.Order;
import com.demo.user.UserProfile;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "payments")
public class Payment {
    public enum PaymentStatus {
        PENDING, COMPLETED, FAILED, REFUNDED
    }

    public enum PaymentMethod {
        CREDIT_CARD, DEBIT_CARD, BANK_TRANSFER, CASH
    }

    @Id
    private Long paymentId;

    @JsonIgnore
    @DBRef
    private Order order;

    @JsonIgnore
    @DBRef
    private UserProfile user;

    private BigDecimal totalAmount;

    private PaymentMethod paymentMethod;

    private PaymentStatus paymentStatus;

    private String transactionId;

    private LocalDateTime paidAt;

    protected Payment() {}
    

    public Payment(Order order, UserProfile user, BigDecimal totalAmount, PaymentMethod paymentMethod, PaymentStatus paymentStatus, String transactionId) {
        this.order = order;
        this.user = user;
        this.totalAmount = totalAmount;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
        this.transactionId = transactionId;
    }

    public Long getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(Long paymentId) {
        this.paymentId = paymentId;
    }

    public Long getOrderId() { return order == null ? null : order.getOrderId(); }

    public Long getUserId() { return user == null ? null : user.getId(); }

    public void setOrder(Order order) { this.order = order; }

    public void setUser(UserProfile user) { this.user = user; }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public LocalDateTime getPaidAt() {
        return paidAt;
    }

    public void setPaidAt(LocalDateTime paidAt) {
        this.paidAt = paidAt;
    }

    public void setTotalAmount(BigDecimal totalAmount){
        if (totalAmount.compareTo(BigDecimal.ZERO) < 0){
            throw new IllegalArgumentException("Total amount cannot be negative");
        }else {
            this.totalAmount = totalAmount;
        }
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) { this.paymentMethod = paymentMethod; }

    public void setPaymentStatus(PaymentStatus paymentStatus) { this.paymentStatus = paymentStatus; }

    public void setTransactionId(String transactionId){
        this.transactionId = transactionId == null || transactionId.isBlank()
                ? null
                : transactionId;
    }
}
