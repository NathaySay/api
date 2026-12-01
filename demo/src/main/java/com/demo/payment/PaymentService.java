package com.demo.payment;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.demo.orders.Order;
import com.demo.orders.OrderRepository;

@Service
@Transactional(readOnly = true)
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;

    public PaymentService(PaymentRepository paymentRepository, OrderRepository orderRepository) {
        this.paymentRepository = paymentRepository;
        this.orderRepository = orderRepository;
    }

    public List<PaymentDto> findall() {
        return paymentRepository.findAllByOrderByPaymentIdAsc().stream().map(PaymentDto::from).toList();
    }

    public PaymentDto findById(Long id) {
        return paymentRepository.findById(id)
                .map(PaymentDto::from)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Payment not found"));
    }

    private Payment findPayment(Long id) {
        return paymentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Payment not found"));
    }

    @Transactional
    public PaymentDto update(Long id, PaymentRequest request) {
        Payment payment = findPayment(id);
        applyRequest(payment, request);
        return PaymentDto.from(paymentRepository.save(payment));
    }

    @Transactional
    public PaymentDto create(PaymentRequest request) {
        Order order = findOrder(request.orderId());
        Payment payment = new Payment(order, order.getUser(), order.getTotalAmount(),
                request.paymentMethod(), request.paymentStatus(), request.transactionId());
        payment.setPaidAt(request.paidAt());
        return PaymentDto.from(paymentRepository.save(payment));
    }

    private void applyRequest(Payment payment, PaymentRequest request) {
        Order order = findOrder(request.orderId());
        payment.setOrder(order);
        payment.setUser(order.getUser());
        payment.setTotalAmount(order.getTotalAmount());
        payment.setPaymentMethod(request.paymentMethod());
        payment.setPaymentStatus(request.paymentStatus());
        payment.setTransactionId(request.transactionId());
        payment.setPaidAt(request.paidAt());
    }

    private Order findOrder(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Order not found"));
    }

    @Transactional
    public void delete(Long id) {
        paymentRepository.delete(findPayment(id));
    }

}
