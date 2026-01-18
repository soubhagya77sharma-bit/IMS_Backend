/*package com.sboot.dto;

import java.util.List;

public class SupplierRatingDTO {
	
	private Long supplierId;
    private String supplierName;
    private Double rating;
    
	public Long getSupplierId() {
		return supplierId;
	}
	public void setSupplierId(Long supplierId) {
		this.supplierId = supplierId;
	}
	public SupplierRatingDTO(Long supplierId, String supplierName, Double rating) {
		super();
		this.supplierId = supplierId;
		this.supplierName = supplierName;
		this.rating = rating;
		
	}
	public String getSupplierName() {
		return supplierName;
	}
	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}
	public Double getRating() {
		return rating;
	}
	public void setRating(Double rating) {
		this.rating = rating;
	}
	
}*/



package com.sboot.dto;

public class SupplierRatingDTO {

    private Long supplierId;
    private String supplierName;
    private Double rating;

    // ✅ Manual rating input fields
    private Double priceRating;
    private Double deliveryRating;
    private Double qualityRating;

    public SupplierRatingDTO() {}

    // Constructor for computed rating display
    public SupplierRatingDTO(Long supplierId, String supplierName, Double rating) {
        this.supplierId = supplierId;
        this.supplierName = supplierName;
        this.rating = rating;
    }

    // Constructor for manual rating input
    public SupplierRatingDTO(Long supplierId, Double priceRating, Double deliveryRating, Double qualityRating) {
        this.supplierId = supplierId;
        this.priceRating = priceRating;
        this.deliveryRating = deliveryRating;
        this.qualityRating = qualityRating;
    }

    // Getters and setters
    public Long getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(Long supplierId) {
        this.supplierId = supplierId;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public Double getPriceRating() {
        return priceRating;
    }

    public void setPriceRating(Double priceRating) {
        this.priceRating = priceRating;
    }

    public Double getDeliveryRating() {
        return deliveryRating;
    }

    public void setDeliveryRating(Double deliveryRating) {
        this.deliveryRating = deliveryRating;
    }

    public Double getQualityRating() {
        return qualityRating;
    }

    public void setQualityRating(Double qualityRating) {
        this.qualityRating = qualityRating;
    }
}
