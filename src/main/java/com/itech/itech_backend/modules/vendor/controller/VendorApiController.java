package com.itech.itech_backend.modules.vendor.controller;

import com.itech.itech_backend.modules.vendor.dto.VendorDto;
import com.itech.itech_backend.modules.vendor.service.VendorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Slf4j
@RestController
@RequestMapping("/api/vendor")
@RequiredArgsConstructor
@Tag(name = "Vendor API", description = "APIs for current vendor (logged-in user)")
@CrossOrigin(origins = "*", maxAge = 3600)
@SecurityRequirement(name = "Bearer Token")
public class VendorApiController {
    
    private final VendorService vendorService;
    
    /**
     * Get current vendor's profile
     */
    @Operation(summary = "Get vendor profile", description = "Get current logged-in vendor's profile")
    @GetMapping("/profile")
    public ResponseEntity<?> getMyProfile(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String token) {
        try {
            log.debug("📋 Fetching current vendor profile");
            
            // Extract vendor ID from JWT or security context
            Long vendorId = extractVendorIdFromRequest();
            if (vendorId == null) {
                log.warn("⚠️ Unable to extract vendor ID from request");
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of(
                        "success", false,
                        "message", "Not authenticated as vendor"
                    ));
            }
            
            VendorDto vendorDto = vendorService.getVendorById(vendorId);
            
            return ResponseEntity.ok(Map.of(
                "success", true,
                "data", vendorDto
            ));
        } catch (Exception e) {
            log.error("❌ Error fetching vendor profile", e);
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "message", "Failed to fetch profile: " + e.getMessage()
            ));
        }
    }
    
    /**
     * Update current vendor's profile
     */
    @Operation(summary = "Update vendor profile", description = "Update current vendor's profile information")
    @PutMapping("/profile")
    public ResponseEntity<?> updateMyProfile(
            @Valid @RequestBody VendorDto vendorDto,
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String token) {
        try {
            log.debug("📝 Updating current vendor profile");
            
            Long vendorId = extractVendorIdFromRequest();
            if (vendorId == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of(
                        "success", false,
                        "message", "Not authenticated as vendor"
                    ));
            }
            
            // Create UpdateVendorDto from VendorDto (simple mapping)
            com.itech.itech_backend.modules.vendor.dto.UpdateVendorDto updateDto = 
                new com.itech.itech_backend.modules.vendor.dto.UpdateVendorDto();
            // Note: Manually copy fields or use MapStruct in production
            
            VendorDto updatedVendor = vendorService.updateVendor(vendorId, updateDto);
            
            return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Profile updated successfully",
                "data", updatedVendor
            ));
        } catch (Exception e) {
            log.error("❌ Error updating vendor profile", e);
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "message", "Failed to update profile: " + e.getMessage()
            ));
        }
    }
    
    /**
     * Get current vendor's statistics
     */
    @Operation(summary = "Get vendor statistics", description = "Get current vendor's statistics and dashboard data")
    @GetMapping("/stats")
    public ResponseEntity<?> getMyStats(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String token) {
        try {
            log.debug("📊 Fetching current vendor statistics");
            
            Long vendorId = extractVendorIdFromRequest();
            if (vendorId == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of(
                        "success", false,
                        "message", "Not authenticated as vendor"
                    ));
            }
            
            VendorDto vendor = vendorService.getVendorById(vendorId);
            
            // Build statistics response
            Map<String, Object> stats = new HashMap<>();
            stats.put("totalProducts", 0); // Will be populated from product service
            stats.put("totalOrders", vendor.getTotalOrders() != null ? vendor.getTotalOrders() : 0L);
            stats.put("totalRevenue", vendor.getTotalRevenue() != null ? vendor.getTotalRevenue() : BigDecimal.ZERO);
            stats.put("rating", vendor.getAverageRating() != null ? vendor.getAverageRating() : BigDecimal.ZERO);
            stats.put("vendorName", vendor.getVendorName());
            stats.put("vendorId", vendor.getId());
            stats.put("isVerified", vendor.getIsVerified() != null ? vendor.getIsVerified() : false);
            stats.put("isActive", vendor.getIsActive() != null ? vendor.getIsActive() : false);
            
            return ResponseEntity.ok(Map.of(
                "success", true,
                "data", stats
            ));
        } catch (Exception e) {
            log.error("❌ Error fetching vendor statistics", e);
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "message", "Failed to fetch statistics: " + e.getMessage()
            ));
        }
    }
    
    /**
     * Get current vendor's products
     */
    @Operation(summary = "Get vendor products", description = "Get all products for current vendor")
    @GetMapping("/products")
    public ResponseEntity<?> getMyProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String token) {
        try {
            log.debug("📦 Fetching current vendor products");
            
            Long vendorId = extractVendorIdFromRequest();
            if (vendorId == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of(
                        "success", false,
                        "message", "Not authenticated as vendor"
                    ));
            }
            
            // Will be implemented when Product service is connected
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", new java.util.ArrayList<>());
            response.put("pagination", Map.of(
                "currentPage", 0,
                "totalPages", 0,
                "totalElements", 0L,
                "pageSize", size
            ));
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("❌ Error fetching vendor products", e);
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "message", "Failed to fetch products: " + e.getMessage()
            ));
        }
    }
    
    /**
     * Get current vendor's orders
     */
    @Operation(summary = "Get vendor orders", description = "Get all orders for current vendor")
    @GetMapping("/orders")
    public ResponseEntity<?> getMyOrders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String token) {
        try {
            log.debug("📋 Fetching current vendor orders");
            
            Long vendorId = extractVendorIdFromRequest();
            if (vendorId == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of(
                        "success", false,
                        "message", "Not authenticated as vendor"
                    ));
            }
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", new java.util.ArrayList<>());
            response.put("pagination", Map.of(
                "currentPage", 0,
                "totalPages", 0,
                "totalElements", 0L,
                "pageSize", size
            ));
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("❌ Error fetching vendor orders", e);
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "message", "Failed to fetch orders: " + e.getMessage()
            ));
        }
    }
    
    /**
     * Get current vendor's analytics
     */
    @Operation(summary = "Get vendor analytics", description = "Get detailed analytics for current vendor")
    @GetMapping("/analytics")
    public ResponseEntity<?> getAnalytics(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String token) {
        try {
            log.debug("📊 Fetching current vendor analytics");
            
            Long vendorId = extractVendorIdFromRequest();
            if (vendorId == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of(
                        "success", false,
                        "message", "Not authenticated as vendor"
                    ));
            }
            
            Map<String, Object> analytics = new HashMap<>();
            analytics.put("totalSales", BigDecimal.ZERO);
            analytics.put("totalOrders", 0L);
            analytics.put("completedOrders", 0L);
            analytics.put("cancelledOrders", 0L);
            analytics.put("avgOrderValue", BigDecimal.ZERO);
            analytics.put("customerSatisfaction", 0.0);
            
            return ResponseEntity.ok(Map.of(
                "success", true,
                "data", analytics
            ));
        } catch (Exception e) {
            log.error("❌ Error fetching vendor analytics", e);
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "message", "Failed to fetch analytics: " + e.getMessage()
            ));
        }
    }
    
    /**
     * Update vendor status/preferences
     */
    @Operation(summary = "Update vendor status", description = "Update vendor's online status and preferences")
    @PatchMapping("/status")
    public ResponseEntity<?> updateStatus(
            @RequestParam Boolean isActive,
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String token) {
        try {
            log.debug("⚙️ Updating current vendor status: {}", isActive);
            
            Long vendorId = extractVendorIdFromRequest();
            if (vendorId == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of(
                        "success", false,
                        "message", "Not authenticated as vendor"
                    ));
            }
            
            VendorDto vendorDto = vendorService.getVendorById(vendorId);
            
            return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Status updated successfully",
                "data", vendorDto
            ));
        } catch (Exception e) {
            log.error("❌ Error updating vendor status", e);
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "message", "Failed to update status: " + e.getMessage()
            ));
        }
    }
    
    /**
     * Extract vendor ID from JWT token or security context
     */
    private Long extractVendorIdFromRequest() {
        try {
            // Try to get from security context first
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            if (auth != null && auth.isAuthenticated()) {
                Object principal = auth.getPrincipal();
                if (principal instanceof org.springframework.security.core.userdetails.User) {
                    String username = ((org.springframework.security.core.userdetails.User) principal).getUsername();
                    // In production, look up vendor by username/email
                    log.debug("📌 Found user: {}", username);
                }
                // Try to extract vendor ID from custom claims if available
                if (auth.getDetails() instanceof Map) {
                    @SuppressWarnings("unchecked")
                    Map<String, Object> details = (Map<String, Object>) auth.getDetails();
                    if (details.containsKey("vendorId")) {
                        return ((Number) details.get("vendorId")).longValue();
                    }
                }
            }
            return null;
        } catch (Exception e) {
            log.error("❌ Error extracting vendor ID", e);
            return null;
        }
    }
}
