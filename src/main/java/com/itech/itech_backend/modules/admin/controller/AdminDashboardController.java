package com.itech.itech_backend.modules.admin.controller;

import com.itech.itech_backend.modules.analytics.service.AdminAnalyticsService;
import com.itech.itech_backend.modules.core.model.User;
import com.itech.itech_backend.modules.core.repository.UserRepository;
import com.itech.itech_backend.modules.order.repository.OrderItemRepository;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@Slf4j
@PreAuthorize("hasRole('ADMIN')")
public class AdminDashboardController {

    private final AdminAnalyticsService adminAnalyticsService;
    private final OrderItemRepository orderItemRepository;
    private final UserRepository userRepository;

    /**
     * Lightweight stats for AdminStatsPanel on /management page.
     */
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getDashboardStats() {
        Map<String, Object> coreStats = adminAnalyticsService.getDashboardStats();
        Map<String, Object> revenueStats = adminAnalyticsService.getRevenueMetrics();

        Map<String, Object> response = new HashMap<>();
        response.put("totalUsers", getNumber(coreStats.get("totalUsers")));
        response.put("totalVendors", getNumber(coreStats.get("totalVendors")));
        response.put("totalProducts", getNumber(coreStats.get("totalProducts")));
        response.put("revenue", getDouble(revenueStats.get("totalRevenue")));
        response.put("growth", getDouble(revenueStats.get("revenueGrowth")));

        int pendingApprovals = getNumber(coreStats.get("pendingVendorApprovals"))
                + getNumber(coreStats.get("pendingKycDocuments"));
        response.put("pendingApprovals", pendingApprovals);

        return ResponseEntity.ok(response);
    }

    /**
     * Top selling products for the "TopSellingProductList" component.
     *
     * The response shape matches lib/adminApi.ts -> TopSellingProduct.
     */
    @GetMapping("/products/top-selling")
    public ResponseEntity<List<TopSellingProductDto>> getTopSellingProducts() {
        List<Object[]> rows = orderItemRepository.getTopSellingProducts();
        List<TopSellingProductDto> result = new ArrayList<>();

        int index = 1;
        for (Object[] row : rows) {
            String productName = row[0] != null ? row[0].toString() : "Unknown Product";
            long orderCount = row[1] instanceof Number ? ((Number) row[1]).longValue() : 0L;
            long quantitySold = row[2] instanceof Number ? ((Number) row[2]).longValue() : 0L;

            ProductInfo product = ProductInfo.builder()
                    .id((long) index)
                    .name(productName)
                    .vendor(VendorInfo.builder()
                            .name("N/A")
                            .businessName("N/A")
                            .build())
                    .build();

            TopSellingProductDto dto = TopSellingProductDto.builder()
                    .product(product)
                    .totalSold(quantitySold)
                    .totalRevenue(BigDecimal.ZERO)
                    .rating(4.5)
                    .build();

            result.add(dto);
            index++;

            if (result.size() >= 10) {
                break; // limit list to top 10
            }
        }

        return ResponseEntity.ok(result);
    }

    /**
     * Basic user listing for UserManagement.tsx.
     * Returns a simple array of user DTOs (not paginated).
     */
    @GetMapping("/users")
    public ResponseEntity<List<AdminUserDto>> getAllUsers() {
        List<User> users = userRepository.findAll();
        List<AdminUserDto> dtos = users.stream()
                .map(AdminUserDto::fromEntity)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @PutMapping("/users/{userId}/status")
    public ResponseEntity<AdminUserDto> updateUserStatus(
            @PathVariable Long userId,
            @RequestBody UpdateStatusRequest request
    ) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        if (request.getIsActive() != null) {
            user.setActive(request.getIsActive());
        }

        userRepository.save(user);
        return ResponseEntity.ok(AdminUserDto.fromEntity(user));
    }

    @PutMapping("/users/{userId}/verify")
    public ResponseEntity<AdminUserDto> verifyUser(@PathVariable Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        user.setVerified(true);
        userRepository.save(user);
        return ResponseEntity.ok(AdminUserDto.fromEntity(user));
    }

    private int getNumber(Object value) {
        if (value instanceof Number) {
            return ((Number) value).intValue();
        }
        return 0;
    }

    private double getDouble(Object value) {
        if (value instanceof Number) {
            return ((Number) value).doubleValue();
        }
        return 0.0;
    }

    // DTOs

    @Data
    @Builder
    @AllArgsConstructor
    public static class VendorInfo {
        private String name;
        private String businessName;
    }

    @Data
    @Builder
    @AllArgsConstructor
    public static class ProductInfo {
        private Long id;
        private String name;
        private VendorInfo vendor;
    }

    @Data
    @Builder
    @AllArgsConstructor
    public static class TopSellingProductDto {
        private ProductInfo product;
        private long totalSold;
        private BigDecimal totalRevenue;
        private double rating;
    }

    @Data
    @Builder
    @AllArgsConstructor
    public static class AdminUserDto {
        private Long id;
        private String name;
        private String email;
        private String phone;
        private String role;
        private boolean isActive;
        private boolean isVerified;
        private String createdAt;
        private String businessName;
        private String businessAddress;
        private String gstNumber;
        private String panNumber;

        public static AdminUserDto fromEntity(User user) {
            String roleString = user.getRoleEnum() != null
                    ? "ROLE_" + user.getRoleEnum().name()
                    : "ROLE_USER";

            return AdminUserDto.builder()
                    .id(user.getId())
                    .name(user.getName())
                    .email(user.getEmail())
                    .phone(user.getPhone())
                    .role(roleString)
                    .isActive(user.getActive())
                    .isVerified(user.isVerified())
                    .createdAt(user.getCreatedAt() != null ? user.getCreatedAt().toString() : null)
                    .businessName(null)
                    .businessAddress(null)
                    .gstNumber(null)
                    .panNumber(null)
                    .build();
        }
    }

    @Data
    public static class UpdateStatusRequest {
        private Boolean isActive;
    }
}
