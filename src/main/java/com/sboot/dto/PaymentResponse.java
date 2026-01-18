package com.sboot.dto;

import java.time.LocalDateTime;

import com.sboot.entity.Payment;

public class PaymentResponse {

    private Long paymentId;
    private Long orderId;
    private String supplierName;
    private String paymentType;
    private Double paymentAmount;
    private String paymentMode;
    private String paymentStatus;
    private LocalDateTime paymentDate;

    // Constructor
    public PaymentResponse(Long paymentId, Long orderId, String supplierName, String paymentType,
                           Double paymentAmount, String paymentMode, String paymentStatus, LocalDateTime paymentDate) {
        this.paymentId = paymentId;
        this.orderId = orderId;
        this.supplierName = supplierName;
        this.paymentType = paymentType;
        this.paymentAmount = paymentAmount;
        this.paymentMode = paymentMode;
        this.paymentStatus = paymentStatus;
        this.paymentDate = paymentDate;
    }
    
 // ✅ Add this static method at the end
    public static PaymentResponse fromEntity(Payment payment) {
        return new PaymentResponse(
            payment.getPaymentId(),
            payment.getPurchaseOrder() != null ? payment.getPurchaseOrder().getPoId() : null,
            payment.getPurchaseOrder() != null && payment.getPurchaseOrder().getSupplier() != null
                    ? payment.getPurchaseOrder().getSupplier().getSuppliersName()
                    : null,
            payment.getPaymentType(),
            payment.getPaymentAmount(),
            payment.getPaymentMode(),
            payment.getPaymentStatus(),
            payment.getPaymentDate()
        );
    }
    
    

    // Getters
    public Long getPaymentId() { return paymentId; }
    public Long getOrderId() { return orderId; }
    public String getSupplierName() { return supplierName; }
    public String getPaymentType() { return paymentType; }
    public Double getPaymentAmount() { return paymentAmount; }
    public String getPaymentMode() { return paymentMode; }
    public String getPaymentStatus() { return paymentStatus; }
    public LocalDateTime getPaymentDate() { return paymentDate; }
}
