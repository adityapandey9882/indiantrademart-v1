package com.itech.itech_backend.modules.core.service;

import com.itech.itech_backend.modules.category.model.Category;
import com.itech.itech_backend.modules.category.repository.CategoryRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Seeds ITM (Indian Trade Mart) categories into the database.
 * Based on the PDF document provided with Head Category, Sub Category structure.
 *
 * This runs on application startup and is idempotent - won't create duplicates
 * if categories already exist.
 */
// @Service  // Disabled - Using CategoryDataInitializerComprehensive instead
@RequiredArgsConstructor
@Slf4j
public class CategoryDataInitializer {

    private final CategoryRepository categoryRepository;

    @PostConstruct
    @Transactional
    public void init() {
        seedCategories();
    }

    private void seedCategories() {
        Map<String, List<String>> categoryHierarchy = new LinkedHashMap<>();
        
        // Build the category hierarchy (Parent -> List of Subcategories)
        categoryHierarchy.put("Properties, Builder & Real Estate", List.of(
            "Residential Flats", "Commercial Space", "Townhouse & Villas", "Plots Developments",
            "Property Verification", "Property Management", "Industrial Properties", "Hotels Resorts",
            "Ready to Move Properties", "Guest House", "Real Estate Agent & Property Dealers"
        ));
        
        categoryHierarchy.put("Survey & Soil Investigation", List.of(
            "Geotechnical Engineering", "Land Survey", "Traffic Survey", "Property Survey",
            "Drone Survey", "LiDAR Survey", "Bathymetric Survey", "GIS Mapping"
        ));
        
        categoryHierarchy.put("Engineering Services", List.of(
            "Industrial & Metal Fabrication", "Metal Finishing & Coating Services",
            "Plant Design & Installation Services", "Electrical & Signaling Contractors",
            "Material Cutting Services", "Manufacturing & Assembling Services",
            "Product Engineering and Prototyping", "Agricultural & Farm Consultants",
            "Waste Management & Control Services", "Dyeing & Printing",
            "Product Packing & Labelling Services", "Door & Window Fabrication Services",
            "Drilling, Boring & Mining Services", "Metal & Plastic Moulding Services",
            "Welding, Soldering & Brazing Service", "Metal Refining and Recycling",
            "Machines & Equipments", "Cranes, Forklift & Lifting Machines",
            "Printing & Binding Services", "Material Handling Machines & Systems",
            "Pollution Control Devices & Machines", "Water Treatment & Purification Plant",
            "Welding Equipments & Machinery", "Industrial Furnaces & Ovens",
            "CNC Machines & Lathe Machine", "Drilling & Boring Equipment",
            "Excavator and Earth Moving Machinery", "Oxygen & Nitrogen Gas Plants",
            "Cooling Tower, Heat Exchanger, Parts", "Chemical Plants & Machinery",
            "Process Control Systems & Equipments", "Air Springs & Compression Springs",
            "Casting, Moulding & Forging Machines", "Dryers & Evaporators",
            "Industrial Mixers & Homogenizers", "Hydraulic Jacks, Lifts & Winches"
        ));
        
        int createdCount = 0;
        
        // Create parent categories first, then their subcategories
        int[] displayOrder = {0};
        for (Map.Entry<String, List<String>> entry : categoryHierarchy.entrySet()) {
            String parentName = entry.getKey();
            List<String> subCategories = entry.getValue();
            final int[] parentDisplayOrder = {displayOrder[0]};
            
            // Create or fetch parent category
            Category parentCategory = categoryRepository.findByName(parentName)
                    .orElseGet(() -> {
                        Category parent = Category.builder()
                                .name(parentName)
                                .displayOrder(parentDisplayOrder[0]++)
                                .isActive(true)
                                .visibleToVendors(true)
                                .visibleToCustomers(true)
                                .categoryLevel(0)
                                .build();
                        try {
                            return categoryRepository.save(parent);
                        } catch (Exception e) {
                            log.warn("Failed to create parent category {}: {}", parentName, e.getMessage());
                            return null;
                        }
                    });
            displayOrder[0] = parentDisplayOrder[0];
            
            if (parentCategory == null) continue;
            
            // Create subcategories
            int subDisplayOrder = 0;
            for (String subCategoryName : subCategories) {
                // Check if subcategory already exists
                if (categoryRepository.findByName(subCategoryName).isEmpty()) {
                    Category subCategory = Category.builder()
                            .name(subCategoryName)
                            .parentCategory(parentCategory)
                            .displayOrder(subDisplayOrder++)
                            .isActive(true)
                            .visibleToVendors(true)
                            .visibleToCustomers(true)
                            .categoryLevel(1)
                            .build();
                    try {
                        categoryRepository.save(subCategory);
                        createdCount++;
                    } catch (Exception e) {
                        log.warn("Failed to seed subcategory {}: {}", subCategoryName, e.getMessage());
                    }
                }
            }
        }

        log.info("✅ CategoryDataInitializer: seeded {} ITM categories (if missing)", createdCount);
    }
}
