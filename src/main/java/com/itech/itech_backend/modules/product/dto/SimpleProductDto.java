package com.itech.itech_backend.modules.product.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * Simple DTO matching frontend format for product creation
 * Maps to CreateProductDto internally
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SimpleProductDto {
    private String name;
    private String description;
    private BigDecimal price;
    private BigDecimal originalPrice;
    private Integer stock;
    private Integer categoryId;
    private String brand;
    private String model;
    private String sku;
    private Integer minOrderQuantity;
    private String unit;
    private String specifications;
    private String tags;
    private BigDecimal gstRate;
    private BigDecimal weight;
    private BigDecimal length;
    private BigDecimal width;
    private BigDecimal height;
    private Boolean freeShipping;
    private BigDecimal shippingCharge;
    private Boolean isActive;
    private List<LocationDto> locations;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class LocationDto {
        private Integer stateId;
        private Integer cityId;
        private String state;
        private String city;
    }

    /**
     * Convert SimpleProductDto to CreateProductDto for backend processing
     */
    public CreateProductDto toCreateProductDto(Long vendorId) {
        CreateProductDto dto = new CreateProductDto();
        
        dto.setVendorId(vendorId);
        dto.setProductName(this.name);
        dto.setDescription(this.description);
        dto.setUnitPrice(this.price != null ? this.price : BigDecimal.ZERO);
        dto.setMrp(this.originalPrice);
        dto.setStockQuantity(this.stock != null ? this.stock : 0);
        dto.setCategory(String.valueOf(this.categoryId));
        dto.setBrand(this.brand);
        dto.setManufacturer(this.model);
        dto.setSku(this.sku != null ? this.sku : "SKU-" + System.currentTimeMillis());
        dto.setMinimumOrderQuantity(this.minOrderQuantity != null ? this.minOrderQuantity : 1);
        dto.setUnitOfMeasure(this.unit != null ? this.unit : "unit");
        dto.setTags(this.tags != null ? (List<String>) (List<?>) List.of(this.tags.split(",")) : null);
        dto.setGstRate(this.gstRate);
        dto.setWeight(this.weight);
        dto.setLength(this.length);
        dto.setWidth(this.width);
        dto.setHeight(this.height);
        dto.setFreeShipping(this.freeShipping != null ? this.freeShipping : false);
        dto.setShippingWeight(this.shippingCharge);
        
        // Set default values for required fields
        dto.setStatus("DRAFT");
        dto.setVisibility("PUBLIC");
        dto.setPricingType("FIXED");
        dto.setStockStatus("IN_STOCK");
        dto.setDescription(this.description != null && this.description.length() >= 10 ? 
                          this.description : this.description + " ");
        
        return dto;
    }
}
