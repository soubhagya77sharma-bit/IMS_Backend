package com.sboot.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sboot.entity.Supplier;

public interface SupplierRepository extends JpaRepository<Supplier, Long> {
	

    Optional<Supplier> findBySuppliersName(String suppliersName);

    // 🔹 Find supplier by email for duplicate check
    Optional<Supplier> findBySuppliersEmail(String suppliersEmail);

    // 🔹 Find supplier by phone for duplicate check
    Optional<Supplier> findBySuppliersPhone(String suppliersPhone);
}