package com.itech.itech_backend.modules.vendor.dto;

import lombok.*;
import java.time.LocalDateTime;
import java.math.BigDecimal;

// ================== INQUIRY ==================
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
class InquiryDto {
    private Long id;
    private String customerName;
    private String customerEmail;
    private String productName;
    private String message;
    private String status;
    private LocalDateTime createdAt;
    private String priority;
}

// ================== INVOICE ==================
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
class InvoiceDto {
    private Long id;
    private String invoiceNumber;
    private String buyerName;
    private BigDecimal amount;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime dueDate;
    private Integer itemCount;
}

// ================== LEAD ==================
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
class LeadDto {
    private Long id;
    private String companyName;
    private String contactName;
    private String email;
    private String phone;
    private String category;
    private String status;
    private BigDecimal potentialValue;
    private LocalDateTime createdAt;
    private String source;
}

// ================== PAGINATED RESPONSES ==================
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
class PaginatedInquiriesDto {
    private java.util.List<InquiryDto> inquiries;
    private long totalElements;
    private int totalPages;
    private int currentPage;
}

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
class PaginatedInvoicesDto {
    private java.util.List<InvoiceDto> invoices;
    private long totalElements;
    private int totalPages;
    private int currentPage;
}

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
class PaginatedLeadsDto {
    private java.util.List<LeadDto> leads;
    private long totalElements;
    private int totalPages;
    private int currentPage;
}
