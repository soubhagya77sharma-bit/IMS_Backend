package com.sboot.service;

import com.sboot.entity.Supplier;
import com.sboot.repository.SupplierRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;

@Service
public class SupplierContactService {

    private final SupplierRepository supplierRepository;

    public SupplierContactService(SupplierRepository supplierRepository) {
        this.supplierRepository = supplierRepository;
    }

    // --------------------------- Get all suppliers ---------------------------
    public List<Supplier> getAllSuppliers() {
        return supplierRepository.findAll();
    }

    // --------------------------- Get supplier by ID ---------------------------
    public Supplier getSupplierById(Long id) {
        return supplierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Supplier not found with id " + id));
    }

    // --------------------------- Update supplier contact info ---------------------------
    public Supplier updateSupplierContact(Long id, String contactPerson, String email, String phone) {
        Supplier supplier = getSupplierById(id);

        // ----------------- Mandatory field check -----------------
        if ((contactPerson == null || contactPerson.isBlank()) &&
            (email == null || email.isBlank()) &&
            (phone == null || phone.isBlank())) {
            throw new RuntimeException("At least one contact field must be provided");
        }

        // ----------------- Email validation & duplicate -----------------
        if (email != null && !email.isBlank()) {
            if (!isValidEmail(email)) {
                throw new RuntimeException("Invalid email format");
            }
            Optional<Supplier> duplicateEmail = supplierRepository.findBySuppliersEmail(email);
            if (duplicateEmail.isPresent() && !duplicateEmail.get().getSuppliersId().equals(id)) {
                throw new RuntimeException("Email already exists for another supplier");
            }
            supplier.setSuppliersEmail(email);
        }

        // ----------------- Phone validation & duplicate -----------------
        if (phone != null && !phone.isBlank()) {
            if (!isValidPhone(phone)) {
                throw new RuntimeException("Invalid phone format");
            }
            Optional<Supplier> duplicatePhone = supplierRepository.findBySuppliersPhone(phone);
            if (duplicatePhone.isPresent() && !duplicatePhone.get().getSuppliersId().equals(id)) {
                throw new RuntimeException("Phone number already exists for another supplier");
            }
            supplier.setSuppliersPhone(phone);
        }

        // ----------------- Contact Person -----------------
        if (contactPerson != null && !contactPerson.isBlank()) {
            supplier.setSuppliersContactPerson(contactPerson);
        }

        return supplierRepository.save(supplier);
    }

    // --------------------------- Delete supplier contact info ---------------------------
    public void deleteSupplierContact(Long id) {
        Supplier supplier = getSupplierById(id);
        supplier.setSuppliersContactPerson(null);
        supplier.setSuppliersEmail(null);
        supplier.setSuppliersPhone(null);
        supplierRepository.save(supplier);
    }

    // --------------------------- Validation helpers ---------------------------
    private boolean isValidEmail(String email) {
        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        return Pattern.compile(regex).matcher(email).matches();
    }

    private boolean isValidPhone(String phone) {
        String regex = "^\\d{10,15}$";
        return Pattern.compile(regex).matcher(phone).matches();
    }
}
