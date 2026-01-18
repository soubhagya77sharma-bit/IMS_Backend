// package com.sboot.controller;

// import com.sboot.dto.SupplierPerformanceDTO;
// import com.sboot.service.SupplierTrackPerformanceService;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;

// @RestController
// @RequestMapping("/api/suppliers/performance")
// public class SupplierTrackPerformanceController {

//     private final SupplierTrackPerformanceService performanceService;

//     public SupplierTrackPerformanceController(SupplierTrackPerformanceService performanceService) {
//         this.performanceService = performanceService;
//     }

//     // ✅ 1. Get all supplier performances
//     @GetMapping
//     public ResponseEntity<List<SupplierPerformanceDTO>> getAllSupplierPerformances() {
//         List<SupplierPerformanceDTO> performances = performanceService.getAllPerformances();
//         return ResponseEntity.ok(performances);
//     }

//     // ✅ 2. Get performance by supplier ID
//     @GetMapping("/{supplierId}")
//     public ResponseEntity<SupplierPerformanceDTO> getPerformanceBySupplierId(@PathVariable Long supplierId) {
//         SupplierPerformanceDTO dto = performanceService.getPerformanceBySupplierId(supplierId);
//         return ResponseEntity.ok(dto);
//     }

//     // ✅ 3. Create or update supplier performance record
//     @PostMapping
//     public ResponseEntity<SupplierPerformanceDTO> savePerformance(@RequestBody SupplierPerformanceDTO performanceDTO) {
//         SupplierPerformanceDTO saved = performanceService.savePerformance(performanceDTO);
//         return ResponseEntity.ok(saved);
//     }

//     // ✅ 4. Delete performance record (optional)
//     @DeleteMapping("/{performanceId}")
//     public ResponseEntity<String> deletePerformance(@PathVariable Long performanceId) {
//         performanceService.deletePerformance(performanceId);
//         return ResponseEntity.ok("Supplier performance record deleted successfully.");
//     }
// }
