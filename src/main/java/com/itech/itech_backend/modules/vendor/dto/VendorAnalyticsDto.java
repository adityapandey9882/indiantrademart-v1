package com.itech.itech_backend.modules.vendor.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VendorAnalyticsDto {

    private Long totalRevenue;
    private Integer totalOrders;
    private Integer totalProducts;
    private Integer activeProducts;
    private Integer inactiveProducts;
    private Double averageRating;
    private Integer totalReviews;
    private Integer lowStockProducts;
    private Long totalViews;
    private Double conversionRate;
    private Double averageOrderValue;
    private Integer returnsCount;
    private String lastUpdated;
    private RevenueChartData revenueChart;
    private SalesChartData salesChart;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class RevenueChartData {
        private String[] months;
        private Long[] revenue;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class SalesChartData {
        private String[] labels;
        private Integer[] values;
    }
}
