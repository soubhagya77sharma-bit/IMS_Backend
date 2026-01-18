/*package com.sboot.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.sboot.dto.SupplierRatingDTO;
import com.sboot.entity.RawMaterial;
import com.sboot.entity.Supplier;
import com.sboot.repository.RawMaterialsRepository;
import com.sboot.repository.SupplierRepository;

@Service
public class SupplierRatingService {

    @Autowired
    private SupplierRepository supplierRepo;

    @Autowired
    private RawMaterialsRepository rawMaterialRepo;

    public List<SupplierRatingDTO> computeRatings() {
        List<Supplier> suppliers = supplierRepo.findAll();
        List<SupplierRatingDTO> result = new ArrayList<>();

        for (Supplier supplier : suppliers) {
            List<RawMaterial> materials = rawMaterialRepo.findBySupplier(supplier);
            double totalScore = 0;
            int validCount = 0;

            for (RawMaterial rm : materials) {
                Float unitPrice = rm.getRwUnitPrice();
                Float minPrice = rawMaterialRepo.findMinPriceByMaterialName(rm.getRwName());

                if (unitPrice == null || minPrice == null || unitPrice <= 0 || minPrice <= 0) {
                    continue; // Skip invalid entries
                }

                // Normalize score: lower unit price = better rating
                double priceScore = minPrice / unitPrice;
                totalScore += priceScore;
                validCount++;
            }

            double avgRating = validCount == 0 ? 0.0 : totalScore / validCount;

            // Persist rating to DB
            supplier.setSupplierRating(avgRating);
            supplierRepo.save(supplier);

            // Return DTO with rating only
            result.add(new SupplierRatingDTO(
                supplier.getSuppliersId(),
                supplier.getSuppliersName(),
                avgRating
            ));
        }

        return result;
    }
}*/




package com.sboot.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sboot.dto.SupplierRatingDTO;
import com.sboot.entity.RawMaterial;
import com.sboot.entity.Supplier;
import com.sboot.repository.RawMaterialsRepository;
import com.sboot.repository.SupplierRepository;

@Service
public class SupplierRatingService {

    @Autowired
    private SupplierRepository supplierRepo;

    @Autowired
    private RawMaterialsRepository rawMaterialRepo;

    // GET: Compute ratings based on raw material prices
    public List<SupplierRatingDTO> computeRatings() {
        List<Supplier> suppliers = supplierRepo.findAll();
        List<SupplierRatingDTO> result = new ArrayList<>();

        for (Supplier supplier : suppliers) {
            List<RawMaterial> materials = rawMaterialRepo.findBySupplier(supplier);
            double totalScore = 0;
            int validCount = 0;

            for (RawMaterial rm : materials) {
                Float unitPrice = rm.getRwUnitPrice();
                Float minPrice = rawMaterialRepo.findMinPriceByMaterialName(rm.getRwName());

                if (unitPrice == null || minPrice == null || unitPrice <= 0 || minPrice <= 0) {
                    continue;
                }

                double priceScore = minPrice / unitPrice;
                totalScore += priceScore;
                validCount++;
            }

            double computedRating = validCount == 0 ? 0.0 : totalScore / validCount;
            Double existingRating = supplier.getSupplierRating();

            // ✅ Preserve manual rating if present
            double finalRating = (existingRating != null && existingRating > 0) ? existingRating : computedRating;

            result.add(new SupplierRatingDTO(
                supplier.getSuppliersId(),
                supplier.getSuppliersName(),
                finalRating
            ));
        }

        return result;
    }

    // POST: Apply manual rating from frontend
    public void applyManualRating(SupplierRatingDTO input) {
        Supplier supplier = supplierRepo.findById(input.getSupplierId())
            .orElseThrow(() -> new RuntimeException("Supplier not found"));

        Double price = input.getPriceRating();
        Double delivery = input.getDeliveryRating();
        Double quality = input.getQualityRating();

        if (price == null || delivery == null || quality == null) {
            throw new IllegalArgumentException("All rating criteria must be provided.");
        }

        double avgRating = (price + delivery + quality) / 3.0;

        supplier.setSupplierRating(avgRating);
        supplierRepo.save(supplier);
    }
}


