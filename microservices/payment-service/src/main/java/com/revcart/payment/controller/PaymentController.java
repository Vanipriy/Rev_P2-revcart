package com.revcart.payment.controller;

import com.revcart.payment.exception.InvalidPaymentDataException;
import com.revcart.payment.exception.PaymentProcessingException;
import com.revcart.payment.model.Payment;
import com.revcart.payment.service.PaymentService;
import com.revcart.payment.dto.RazorpayPaymentVerification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/payments")
public class PaymentController {
    
    @Autowired
    private PaymentService paymentService;
    
    @PostMapping("/create-order")
    public ResponseEntity<?> createOrder(@RequestParam Long orderId, @RequestParam Long userId, @RequestParam Double amount) {
        if (amount == null || amount <= 0) {
            throw new InvalidPaymentDataException("Amount must be greater than 0");
        }
        if (orderId == null || userId == null) {
            throw new InvalidPaymentDataException("Order ID and User ID are required");
        }
        try {
            return ResponseEntity.ok(paymentService.createRazorpayOrder(orderId, userId, amount));
        } catch (Exception e) {
            throw new PaymentProcessingException("Failed to create order: " + e.getMessage());
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Payment> getPaymentById(@PathVariable Long id) {
        return ResponseEntity.ok(paymentService.getPaymentById(id));
    }
    
    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<Payment>> getPaymentsByOrderId(@PathVariable Long orderId) {
        return ResponseEntity.ok(paymentService.getPaymentsByOrderId(orderId));
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Payment>> getPaymentsByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(paymentService.getPaymentsByUserId(userId));
    }
    
    @PostMapping("/{id}/refund")
    public ResponseEntity<Payment> refundPayment(@PathVariable Long id) {
        return ResponseEntity.ok(paymentService.refundPayment(id));
    }
    
    @PostMapping("/verify")
    public ResponseEntity<Payment> verifyPayment(@RequestBody RazorpayPaymentVerification verification) {
        if (verification == null || verification.getRazorpayPaymentId() == null || verification.getRazorpaySignature() == null) {
            throw new InvalidPaymentDataException("Payment verification data is incomplete");
        }
        return ResponseEntity.ok(paymentService.verifyAndUpdatePayment(verification));
    }
}
