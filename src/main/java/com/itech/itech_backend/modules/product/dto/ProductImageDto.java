package com.itech.itech_backend.modules.product.dto;

import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductImageDto {

    private Long id;
    private Long productId;
    private String imageUrl;
    private String imageFilename;
    private Integer displayOrder;
    private Boolean isPrimary;
    private String altText;
    private Long fileSize;
    private String mimeType;
    private LocalDateTime createdAt;
    private String createdBy;
}
