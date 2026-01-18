//package com.sboot.entity;
//
//import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
//import jakarta.persistence.*;
//<<<<<<< HEAD
//import java.sql.Timestamp;
//=======
//import java.time.LocalDateTime;
//>>>>>>> sumit
//
//@Entity
//@Table(name = "PAYMENT")
//@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
//public class Payment {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "payment_seq_gen")
//    @SequenceGenerator(
//        name = "payment_seq_gen",
//        sequenceName = "PAYMENT_SEQ",
//        allocationSize = 1
//    )
//    @Column(name = "PAYMENTID")
//    private Long paymentId;
//
//    @Column(name = "PAYMENTTYPE")
//    private String paymentType;
//
//    @Column(name = "PAYMENTAMOUNT", nullable = false)
//    private Double paymentAmount;
//
//    @Column(name = "PAYMENTMODE")
//    private String paymentMode;
//
//    @Column(name = "PAYMENTSTATUS")
//    private String paymentStatus;
//
//<<<<<<< HEAD
//    @Column(name = "PAYMENT_DATE")
//    private Timestamp paymentDate;
//
//    @ManyToOne
//=======
//    @Column(name = "PAYMENTDATE")
//    private LocalDateTime paymentDate;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//>>>>>>> sumit
//    @JoinColumn(name = "POID")
//    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "items", "customer", "user"})
//    private PurchaseOrder purchaseOrder;
//
//<<<<<<< HEAD
//    // Optional transient fields for runtime data (not stored in DB)
//    @Transient
//    private String transactionReference;
//
//    @Transient
//    private String paidByUserId;
//
//    @Transient
//    private String remarks;
//
//    // Constructors
//    public Payment() {
//        this.paymentStatus = "PENDING";
//    }
//
//    public Payment(PurchaseOrder order, Double amount) {
//        this.purchaseOrder = order;
//        this.paymentAmount = amount;
//        this.paymentStatus = "PENDING";
//    }
//
//    // Getters and Setters
//    public Long getPaymentId() {
//        return paymentId;
//    }
//=======
//    // Getters & Setters
//    public Long getPaymentId() { return paymentId; }
//    public void setPaymentId(Long paymentId) { this.paymentId = paymentId; }
//>>>>>>> sumit
//
//    public void setPaymentId(Long paymentId) {
//        this.paymentId = paymentId;
//    }
//
//    public String getPaymentType() {
//        return paymentType;
//    }
//
//    public void setPaymentType(String paymentType) {
//        this.paymentType = paymentType;
//    }
//
//    public Double getPaymentAmount() {
//        return paymentAmount;
//    }
//
//<<<<<<< HEAD
//    public void setPaymentAmount(Double paymentAmount) {
//        this.paymentAmount = paymentAmount;
//    }
//
//    public String getPaymentMode() {
//        return paymentMode;
//    }
//
//    public void setPaymentMode(String paymentMode) {
//        this.paymentMode = paymentMode;
//    }
//
//    public String getPaymentStatus() {
//        return paymentStatus;
//    }
//
//    public void setPaymentStatus(String paymentStatus) {
//        this.paymentStatus = paymentStatus;
//    }
//
//    public Timestamp getPaymentDate() {
//        return paymentDate;
//    }
//
//    public void setPaymentDate(Timestamp paymentDate) {
//        this.paymentDate = paymentDate;
//    }
//
//    public PurchaseOrder getPurchaseOrder() {
//        return purchaseOrder;
//    }
//
//    public void setPurchaseOrder(PurchaseOrder purchaseOrder) {
//        this.purchaseOrder = purchaseOrder;
//    }
//
//    public String getTransactionReference() {
//        return transactionReference;
//    }
//
//    public void setTransactionReference(String transactionReference) {
//        this.transactionReference = transactionReference;
//    }
//
//    public String getPaidByUserId() {
//        return paidByUserId;
//    }
//
//    public void setPaidByUserId(String paidByUserId) {
//        this.paidByUserId = paidByUserId;
//    }
//
//    public String getRemarks() {
//        return remarks;
//    }
//
//    public void setRemarks(String remarks) {
//        this.remarks = remarks;
//    }
//=======
//    public LocalDateTime getPaymentDate() { return paymentDate; }
//    public void setPaymentDate(LocalDateTime paymentDate) { this.paymentDate = paymentDate; }
//
//    public PurchaseOrder getPurchaseOrder() { return purchaseOrder; }
//    public void setPurchaseOrder(PurchaseOrder purchaseOrder) { this.purchaseOrder = purchaseOrder; }
//>>>>>>> sumit
//}


package com.sboot.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "PAYMENT")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "payment_seq_gen")
    @SequenceGenerator(
        name = "payment_seq_gen",
        sequenceName = "PAYMENT_SEQ",
        allocationSize = 1
    )
    @Column(name = "PAYMENTID")
    private Long paymentId;

    @Column(name = "PAYMENTTYPE")
    private String paymentType;

    @Column(name = "PAYMENTAMOUNT", nullable = false)
    private Double paymentAmount;

    @Column(name = "PAYMENTMODE")
    private String paymentMode;

    @Column(name = "PAYMENTSTATUS")
    private String paymentStatus;

    @Column(name = "PAYMENTDATE")
    private LocalDateTime paymentDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "POID")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "items", "customer", "user"})
    private PurchaseOrder purchaseOrder;

    // Optional transient fields for runtime data (not stored in DB)
    @Transient
    private String transactionReference;

    @Transient
    private String paidByUserId;

    @Transient
    private String remarks;

    // Constructors
    public Payment() {
        this.paymentStatus = "PENDING";
    }

    public Payment(PurchaseOrder order, Double amount) {
        this.purchaseOrder = order;
        this.paymentAmount = amount;
        this.paymentStatus = "PENDING";
    }

    // Getters and Setters
    public Long getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(Long paymentId) {
        this.paymentId = paymentId;
    }

    public String getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }

    public Double getPaymentAmount() {
        return paymentAmount;
    }

    public void setPaymentAmount(Double paymentAmount) {
        this.paymentAmount = paymentAmount;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDateTime paymentDate) {
        this.paymentDate = paymentDate;
    }

    public PurchaseOrder getPurchaseOrder() {
        return purchaseOrder;
    }

    public void setPurchaseOrder(PurchaseOrder purchaseOrder) {
        this.purchaseOrder = purchaseOrder;
    }

    public String getTransactionReference() {
        return transactionReference;
    }

    public void setTransactionReference(String transactionReference) {
        this.transactionReference = transactionReference;
    }

    public String getPaidByUserId() {
        return paidByUserId;
    }

    public void setPaidByUserId(String paidByUserId) {
        this.paidByUserId = paidByUserId;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}
