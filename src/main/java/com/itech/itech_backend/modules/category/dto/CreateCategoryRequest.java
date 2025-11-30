package com.itech.itech_backend.modules.category.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateCategoryRequest {
    
    @NotBlank(message = "Category name is required")
    private String name;
    
    private String description;
    
    @NotNull(message = "Category level is required (0=Main, 1=Sub, 2=Micro)")
    private Integer categoryLevel;  // 0, 1, or 2
    
    private Long parentCategoryId;  // Required if level > 0
    
    private Integer displayOrder;
    
    @Builder.Default
    private Boolean isActive = true;
    
    @Builder.Default
    private Boolean visibleToVendors = true;
    
    @Builder.Default
    private Boolean visibleToCustomers = true;
}
