package com.itech.itech_backend.modules.category.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CategoryDTO {
    private Long id;
    private String name;
    private String slug;
    private String description;
    private Integer categoryLevel;  // 0 = Main, 1 = Sub, 2 = Micro
    private Long parentCategoryId;
    private Integer displayOrder;
    private Boolean isActive;
    private Boolean visibleToVendors;
    private Boolean visibleToCustomers;
    private List<CategoryDTO> children;
    private Long productCount;  // For info display
}
