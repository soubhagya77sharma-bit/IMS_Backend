package com.sboot.service;

import com.sboot.dto.PaymentRequest;
import com.sboot.dto.PaymentResponse;
import com.sboot.entity.Payment;
import com.sboot.entity.PurchaseOrder;
import com.sboot.repository.PaymentRepository;
import com.sboot.repository.PurchaseOrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final PurchaseOrderRepository purchaseOrderRepository;

    public PaymentService(PaymentRepository paymentRepository, PurchaseOrderRepository purchaseOrderRepository) {
        this.paymentRepository = paymentRepository;
        this.purchaseOrderRepository = purchaseOrderRepository;
    }

//    @Transactional
//    public PaymentResponse createPayment(Long orderId, PaymentRequest request) {
//        PurchaseOrder order = purchaseOrderRepository.findById(orderId)
//                .orElseThrow(() -> new RuntimeException("Order not found with ID: " + orderId));
//
//        // Determine payment type
//        String paymentType = (order.getSupplier().getSuppliersId() == 4)
//                ? "CUSTOMER ORDER"
//                : "SUPPLIER ORDER";
//
//        // Calculate total amount from order items
//        double totalAmount = order.getItems().stream()
//                .mapToDouble(item -> item.getPoiCost() * item.getPoiQuantity())
//                .sum();
//
//        Payment payment = new Payment();
//        payment.setPurchaseOrder(order);
//        payment.setPaymentType(paymentType);
//        payment.setPaymentAmount(totalAmount);
//        payment.setPaymentMode(request.getPaymentMode());
//        payment.setPaymentStatus("SUCCESSFUL");
//        payment.setPaymentDate(LocalDateTime.now());
//
//        Payment saved = paymentRepository.save(payment);
//
//        return new PaymentResponse(
//                saved.getPaymentId(),
//                orderId,
//                order.getSupplier().getSuppliersName(),
//                paymentType,
//                totalAmount,
//                request.getPaymentMode(),
//                "SUCCESSFUL",
//                saved.getPaymentDate()
//        );
//    }
    
    @Transactional
    public PaymentResponse createPayment(Long orderId, PaymentRequest request) {
        // Find the existing payment for this order
        Payment payment = paymentRepository.findByPurchaseOrder_PoId(orderId)
                .orElseThrow(() -> new RuntimeException("No pending payment found for this order."));

        // Update payment details instead of creating a new record
        payment.setPaymentMode(request.getPaymentMode());
        payment.setPaymentStatus("SUCCESSFUL");
        payment.setPaymentDate(LocalDateTime.now());

        paymentRepository.save(payment);

        return PaymentResponse.fromEntity(payment);
    }


    public List<PaymentResponse> getPaymentsByType(String type) {
        return paymentRepository.findAll().stream()
                .filter(p -> p.getPaymentType().equalsIgnoreCase(type))
                .map(p -> new PaymentResponse(
                        p.getPaymentId(),
                        p.getPurchaseOrder().getPoId(),
                        p.getPurchaseOrder().getSupplier().getSuppliersName(),
                        p.getPaymentType(),
                        p.getPaymentAmount(),
                        p.getPaymentMode(),
                        p.getPaymentStatus(),
                        p.getPaymentDate()
                ))
                .collect(Collectors.toList());
    }
    
 
}

// added
