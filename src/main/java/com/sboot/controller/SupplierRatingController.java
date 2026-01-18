/*package com.sboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sboot.dto.SupplierRatingDTO;
import com.sboot.service.SupplierRatingService;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierRatingController {

    @Autowired
    private SupplierRatingService ratingService;

    @GetMapping("/ratings")
    public ResponseEntity<List<SupplierRatingDTO>> getRatings() {
        return ResponseEntity.ok(ratingService.computeRatings());
    }
}*/





/*package com.sboot.controller;

import com.sboot.dto.SupplierRatingDTO;
import com.sboot.service.SupplierRatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/supplier-ratings")
@CrossOrigin(origins = "*") // Allow frontend access
public class SupplierRatingController {

    @Autowired
    private SupplierRatingService ratingService;

    @GetMapping
    public List<SupplierRatingDTO> getSupplierRatings() {
        return ratingService.computeRatings();
    }
}*/





package com.sboot.controller;

import com.sboot.dto.SupplierRatingDTO;
import com.sboot.service.SupplierRatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/supplier-ratings")
@CrossOrigin(origins = "*") // Allow frontend access
public class SupplierRatingController {

    @Autowired
    private SupplierRatingService ratingService;

    // GET: Compute and return ratings
    @GetMapping
    public List<SupplierRatingDTO> getSupplierRatings() {
        return ratingService.computeRatings();
    }

    // POST: Accept manual rating input
    @PostMapping("/manual")
    public ResponseEntity<Map<String, String>> rateSupplier(@RequestBody SupplierRatingDTO input) {
        ratingService.applyManualRating(input);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Rating saved.");
        return ResponseEntity.ok(response);
    }
}

