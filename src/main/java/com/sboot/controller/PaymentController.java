package com.sboot.controller;

import com.sboot.dto.PaymentRequest;
import com.sboot.dto.PaymentResponse;
import com.sboot.service.PaymentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    // ✅ Make a new payment (URL takes orderId)
    @PostMapping("/{orderId}")
    public PaymentResponse makePayment(@PathVariable Long orderId, @RequestBody PaymentRequest request) {
        return paymentService.createPayment(orderId, request);
    }

    // ✅ Filter payments: /api/payments/type/CUSTOMER ORDER or SUPPLIER ORDER
    @GetMapping("/type/{type}")
    public List<PaymentResponse> getPaymentsByType(@PathVariable String type) {
        return paymentService.getPaymentsByType(type);
    }
//    // ✅ Get all payments by STATUS (Pending, Successful, Failed)
//    @GetMapping("/status/{status}")
//    public List<PaymentResponse> getPaymentsByStatus(@PathVariable String status) {
//        return paymentService.getPaymentsByStatus(status);
//    }
    
}
