////package com.sboot.repository;
////
////<<<<<<< HEAD
////import com.sboot.entity.Payment;
////import org.springframework.data.jpa.repository.JpaRepository;
////import org.springframework.data.jpa.repository.Query;
////import org.springframework.data.repository.query.Param;
////import org.springframework.stereotype.Repository;
////
////import java.util.List;
////
////@Repository
////public interface PaymentRepository extends JpaRepository<Payment, Long> {
////
////    // Find all payments for a specific order
////    List<Payment> findByOrderId(Long orderId);
////
////    // Find payments by status
////    List<Payment> findByStatus(String status);
////
////    // Calculate total paid amount for an order
////    @Query("SELECT COALESCE(SUM(p.amount), 0) FROM Payment p WHERE p.orderId = :orderId AND p.status = 'COMPLETED'")
////    Double getTotalPaidAmountForOrder(@Param("orderId") Long orderId);
////
////    // Get all completed payments for a specific order
////    @Query("SELECT p FROM Payment p WHERE p.orderId = :orderId AND p.status = 'COMPLETED' ORDER BY p.paymentDate DESC")
////    List<Payment> getCompletedPaymentsByOrderId(@Param("orderId") Long orderId);
////
////    // Check if order is fully paid
////    @Query("SELECT CASE WHEN COUNT(p) > 0 THEN true ELSE false END FROM Payment p WHERE p.orderId = :orderId AND p.status = 'COMPLETED'")
////    boolean hasCompletedPayments(@Param("orderId") Long orderId);
////}
////=======
////import org.springframework.data.jpa.repository.JpaRepository;
////import com.sboot.entity.Payment;
////
////public interface PaymentRepository extends JpaRepository<Payment, Long> {
////}
////>>>>>>> sumit
//
//
//
//
//package com.sboot.repository;
//
//import com.sboot.entity.Payment;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//<<<<<<< HEAD
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//
//import java.util.List;
//=======
//import org.springframework.stereotype.Repository;
//import java.util.List;
////
////@Repository
////public interface PaymentRepository extends JpaRepository<Payment, Long> {
////
////    // Fetch all customer payments
////    @Query("SELECT p FROM Payment p WHERE p.paymentType = 'Customer Order'")
////    List<Payment> findCustomerPayments();
////
////    // Fetch all supplier payments
////    @Query("SELECT p FROM Payment p WHERE p.paymentType = 'Supplier Order'")
////    List<Payment> findSupplierPayments();
////    
////   // List<Payment> findByPaymentStatus(String paymentStatus);
////    
////    
////}
//import java.util.Optional;
//
//>>>>>>> sumit
//
//@Repository
//public interface PaymentRepository extends JpaRepository<Payment, Long> {
//
//<<<<<<< HEAD
//    // Find all payments for a specific Purchase Order
//    @Query("SELECT p FROM Payment p WHERE p.purchaseOrder.id = :orderId")
//    List<Payment> findByPurchaseOrderId(@Param("orderId") Long orderId);
//
//    // Find payments by status
//    List<Payment> findByPaymentStatus(String status);
//
//    // Calculate total paid amount for a purchase order
//    @Query("SELECT COALESCE(SUM(p.paymentAmount), 0) FROM Payment p WHERE p.purchaseOrder.id = :orderId AND p.paymentStatus = 'COMPLETED'")
//    Double getTotalPaidAmountForOrder(@Param("orderId") Long orderId);
//
//    // Get all completed payments for a specific purchase order
//    @Query("SELECT p FROM Payment p WHERE p.purchaseOrder.id = :orderId AND p.paymentStatus = 'COMPLETED' ORDER BY p.paymentDate DESC")
//    List<Payment> getCompletedPaymentsByOrderId(@Param("orderId") Long orderId);
//
//    // Check if a purchase order has any completed payments
//    @Query("SELECT CASE WHEN COUNT(p) > 0 THEN true ELSE false END FROM Payment p WHERE p.purchaseOrder.id = :orderId AND p.paymentStatus = 'COMPLETED'")
//    boolean hasCompletedPayments(@Param("orderId") Long orderId);
//=======
//    Optional<Payment> findByPurchaseOrder_PoId(Long poId);
//
//    List<Payment> findByPaymentType(String paymentType);
//
//    List<Payment> findByPaymentStatus(String paymentStatus);
//>>>>>>> sumit
//}
//


//....................................................................................


//package com.sboot.repository;
//
//import com.sboot.entity.Payment;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//
//import java.util.List;
//import java.util.Optional;
//
//@Repository
//public interface PaymentRepository extends JpaRepository<Payment, Long> {
//
//    // Find all payments for a specific Purchase Order
//    @Query("SELECT p FROM Payment p WHERE p.purchaseOrder.paymentId = :orderId")
//    List<Payment> findByPurchaseOrderId(@Param("orderId") Long orderId);
//
//    // Find payments by type
//    List<Payment> findByPaymentType(String paymentType);
//
//    // Find payments by status
//    List<Payment> findByPaymentStatus(String paymentStatus);
//
//    // Calculate total paid amount for a purchase order
//    @Query("SELECT COALESCE(SUM(p.paymentAmount), 0) FROM Payment p WHERE p.purchaseOrder.paymentId = :orderId AND p.paymentStatus = 'COMPLETED'")
//    Double getTotalPaidAmountForOrder(@Param("orderId") Long orderId);
//
//    // Get all completed payments for a specific purchase order
//    @Query("SELECT p FROM Payment p WHERE p.purchaseOrder.paymentId = :orderId AND p.paymentStatus = 'COMPLETED' ORDER BY p.paymentDate DESC")
//    List<Payment> getCompletedPaymentsByOrderId(@Param("orderId") Long orderId);
//
//    // Check if a purchase order has any completed payments
//    @Query("SELECT CASE WHEN COUNT(p) > 0 THEN true ELSE false END FROM Payment p WHERE p.purchaseOrder.paymentId = :orderId AND p.paymentStatus = 'COMPLETED'")
//    boolean hasCompletedPayments(@Param("orderId") Long orderId);
//
//    // Optional fetch by purchase order ID
//    Optional<Payment> findByPurchaseOrder_PoId(Long poId);
//}


//......................................................
//........................................................


package com.sboot.repository;

import com.sboot.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    // Find all payments for a specific Purchase Order
    @Query("SELECT p FROM Payment p WHERE p.purchaseOrder.poId = :orderId")
    List<Payment> findByPurchaseOrderId(@Param("orderId") Long orderId);

    // Find payments by type
    List<Payment> findByPaymentType(String paymentType);

    // Find payments by status
    List<Payment> findByPaymentStatus(String paymentStatus);

    // Calculate total paid amount for a purchase order
    @Query("SELECT COALESCE(SUM(p.paymentAmount), 0) FROM Payment p WHERE p.purchaseOrder.poId = :orderId AND p.paymentStatus = 'COMPLETED'")
    Double getTotalPaidAmountForOrder(@Param("orderId") Long orderId);

    // Get all completed payments for a specific purchase order
    @Query("SELECT p FROM Payment p WHERE p.purchaseOrder.poId = :orderId AND p.paymentStatus = 'COMPLETED' ORDER BY p.paymentDate DESC")
    List<Payment> getCompletedPaymentsByOrderId(@Param("orderId") Long orderId);

    // Check if a purchase order has any completed payments
    @Query("SELECT CASE WHEN COUNT(p) > 0 THEN true ELSE false END FROM Payment p WHERE p.purchaseOrder.poId = :orderId AND p.paymentStatus = 'COMPLETED'")
    boolean hasCompletedPayments(@Param("orderId") Long orderId);

    Optional<Payment> findByPurchaseOrder_PoId(Long poId);
}
