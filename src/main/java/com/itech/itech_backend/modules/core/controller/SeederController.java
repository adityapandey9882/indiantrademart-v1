package com.itech.itech_backend.modules.core.controller;

import com.itech.itech_backend.modules.core.service.LocationDataInitializer;
import com.itech.itech_backend.modules.core.service.ITMCategorySeeder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * Manual seeder endpoint - ADMIN ONLY
 * Used to trigger location and category seeding if initial seeding failed
 */
@RestController
@RequestMapping("/api/admin/seed")
@RequiredArgsConstructor
@Slf4j
public class SeederController {

    private final LocationDataInitializer locationDataInitializer;
    private final ITMCategorySeeder itmCategorySeeder;

    /**
     * Manually trigger location seeding
     * Endpoint: POST /api/admin/seed/locations
     */
    @PostMapping("/locations")
    public ResponseEntity<?> seedLocations() {
        try {
            log.info("🌱 Manual location seeding triggered by admin");
            locationDataInitializer.seedIndianLocations();
            
            Map<String, String> response = new HashMap<>();
            response.put("status", "success");
            response.put("message", "Locations seeding completed");
            response.put("timestamp", String.valueOf(System.currentTimeMillis()));
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("❌ Error during location seeding:", e);
            Map<String, String> error = new HashMap<>();
            error.put("status", "error");
            error.put("message", "Seeding failed: " + e.getMessage());
            return ResponseEntity.internalServerError().body(error);
        }
    }

    /**
     * Manually trigger category seeding
     * Endpoint: POST /api/admin/seed/categories
     */
    @PostMapping("/categories")
    public ResponseEntity<?> seedCategories() {
        try {
            log.info("🌱 Manual category seeding triggered by admin");
            itmCategorySeeder.seedAllCategories();
            
            Map<String, String> response = new HashMap<>();
            response.put("status", "success");
            response.put("message", "Categories seeding completed");
            response.put("timestamp", String.valueOf(System.currentTimeMillis()));
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("❌ Error during category seeding:", e);
            Map<String, String> error = new HashMap<>();
            error.put("status", "error");
            error.put("message", "Seeding failed: " + e.getMessage());
            return ResponseEntity.internalServerError().body(error);
        }
    }

    /**
     * Trigger both seeders
     * Endpoint: POST /api/admin/seed/all
     */
    @PostMapping("/all")
    public ResponseEntity<?> seedAll() {
        try {
            log.info("🌱 Full seeding triggered - locations + categories");
            
            locationDataInitializer.seedIndianLocations();
            log.info("✅ Locations seeded");
            
            itmCategorySeeder.seedAllCategories();
            log.info("✅ Categories seeded");
            
            Map<String, String> response = new HashMap<>();
            response.put("status", "success");
            response.put("message", "All data seeded successfully");
            response.put("locations", "completed");
            response.put("categories", "completed");
            response.put("timestamp", String.valueOf(System.currentTimeMillis()));
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("❌ Error during full seeding:", e);
            Map<String, String> error = new HashMap<>();
            error.put("status", "error");
            error.put("message", "Full seeding failed: " + e.getMessage());
            return ResponseEntity.internalServerError().body(error);
        }
    }
}
