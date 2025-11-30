package com.itech.itech_backend.modules.product.service;

import com.itech.itech_backend.modules.product.dto.ProductImageDto;
import com.itech.itech_backend.modules.product.model.Product;
import com.itech.itech_backend.modules.product.model.ProductImage;
import com.itech.itech_backend.modules.product.repository.ProductImageRepository;
import com.itech.itech_backend.modules.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductImageService {

    private final ProductImageRepository productImageRepository;
    private final ProductRepository productRepository;
    private final FileStorageService fileStorageService;

    /**
     * Upload images for a product (max 5 images)
     */
    @Transactional
    public List<ProductImageDto> uploadProductImages(Long productId, List<MultipartFile> files, String username) throws IOException {
        log.info("📸 Uploading {} images for product {}", files.size(), productId);

        Product product = productRepository.findById(productId)
            .orElseThrow(() -> new IllegalArgumentException("Product not found: " + productId));

        // Check existing images count
        long existingImageCount = productImageRepository.countByProductId(productId);
        if (existingImageCount + files.size() > 5) {
            throw new IllegalArgumentException("Cannot exceed 5 images per product. Current: " + existingImageCount);
        }

        // Get current max display order
        List<ProductImage> existingImages = productImageRepository.findByProductIdOrderByDisplayOrder(productId);
        Integer nextDisplayOrder = existingImages.isEmpty() ? 0 : existingImages.get(existingImages.size() - 1).getDisplayOrder() + 1;

        List<ProductImageDto> uploadedImages = new java.util.ArrayList<>();

        for (MultipartFile file : files) {
            if (!file.isEmpty()) {
                String relativePath = fileStorageService.storeProductImage(file, product.getVendor().getId(), productId);

                ProductImage image = ProductImage.builder()
                    .product(product)
                    .imageUrl(relativePath)
                    .imageFilename(file.getOriginalFilename())
                    .displayOrder(nextDisplayOrder)
                    .isPrimary(existingImages.isEmpty() && nextDisplayOrder == 0)
                    .fileSize(file.getSize())
                    .mimeType(file.getContentType())
                    .createdBy(username)
                    .build();

                ProductImage savedImage = productImageRepository.save(image);
                uploadedImages.add(convertToDto(savedImage));
                nextDisplayOrder++;
            }
        }

        log.info("✅ Successfully uploaded {} images for product {}", uploadedImages.size(), productId);
        return uploadedImages;
    }

    /**
     * Get all images for a product
     */
    @Transactional(readOnly = true)
    public List<ProductImageDto> getProductImages(Long productId) {
        log.debug("Fetching images for product {}", productId);

        if (!productRepository.existsById(productId)) {
            throw new IllegalArgumentException("Product not found: " + productId);
        }

        return productImageRepository.findByProductIdOrderByDisplayOrder(productId).stream()
            .map(this::convertToDto)
            .collect(Collectors.toList());
    }

    /**
     * Get specific image by ID
     */
    @Transactional(readOnly = true)
    public ProductImageDto getImageById(Long imageId) {
        log.debug("Fetching image {}", imageId);

        ProductImage image = productImageRepository.findById(imageId)
            .orElseThrow(() -> new IllegalArgumentException("Image not found: " + imageId));

        return convertToDto(image);
    }

    /**
     * Delete specific image
     */
    @Transactional
    public void deleteImage(Long imageId) throws IOException {
        log.info("🗑️ Deleting image {}", imageId);

        ProductImage image = productImageRepository.findById(imageId)
            .orElseThrow(() -> new IllegalArgumentException("Image not found: " + imageId));

        // Delete file from storage
        fileStorageService.deleteProductImage(image.getImageUrl());

        // If this was primary, make next image primary
        if (image.getIsPrimary()) {
            List<ProductImage> otherImages = productImageRepository.findByProductIdOrderByDisplayOrder(image.getProduct().getId())
                .stream()
                .filter(img -> !img.getId().equals(imageId))
                .collect(Collectors.toList());

            if (!otherImages.isEmpty()) {
                ProductImage newPrimary = otherImages.get(0);
                newPrimary.markAsPrimary();
                productImageRepository.save(newPrimary);
            }
        }

        // Delete from database
        productImageRepository.delete(image);
        log.info("✅ Image deleted successfully");
    }

    /**
     * Delete all images for a product
     */
    @Transactional
    public void deleteAllProductImages(Long productId) throws IOException {
        log.info("🗑️ Deleting all images for product {}", productId);

        Product product = productRepository.findById(productId)
            .orElseThrow(() -> new IllegalArgumentException("Product not found: " + productId));

        // Delete files from storage
        fileStorageService.deleteProductImages(product.getVendor().getId(), productId);

        // Delete from database
        productImageRepository.deleteByProductId(productId);
        log.info("✅ All images deleted for product {}", productId);
    }

    /**
     * Set image as primary
     */
    @Transactional
    public void setPrimaryImage(Long imageId) {
        log.info("⭐ Setting image {} as primary", imageId);

        ProductImage image = productImageRepository.findById(imageId)
            .orElseThrow(() -> new IllegalArgumentException("Image not found: " + imageId));

        Long productId = image.getProduct().getId();

        // Unmark all other images as primary
        List<ProductImage> allImages = productImageRepository.findByProductId(productId);
        for (ProductImage img : allImages) {
            if (!img.getId().equals(imageId)) {
                img.unmarkAsPrimary();
                productImageRepository.save(img);
            }
        }

        // Mark this image as primary
        image.markAsPrimary();
        productImageRepository.save(image);
        log.info("✅ Image {} set as primary", imageId);
    }

    /**
     * Update image display order
     */
    @Transactional
    public void updateDisplayOrder(Long imageId, Integer displayOrder) {
        log.info("Updating display order for image {} to {}", imageId, displayOrder);

        ProductImage image = productImageRepository.findById(imageId)
            .orElseThrow(() -> new IllegalArgumentException("Image not found: " + imageId));

        image.setDisplayOrder(displayOrder);
        productImageRepository.save(image);
    }

    /**
     * Update alt text for image
     */
    @Transactional
    public void updateAltText(Long imageId, String altText) {
        log.info("Updating alt text for image {}", imageId);

        ProductImage image = productImageRepository.findById(imageId)
            .orElseThrow(() -> new IllegalArgumentException("Image not found: " + imageId));

        image.setAltText(altText);
        productImageRepository.save(image);
    }

    /**
     * Check if product has images
     */
    @Transactional(readOnly = true)
    public boolean hasProductImages(Long productId) {
        return productImageRepository.hasImages(productId);
    }

    /**
     * Get primary image for product
     */
    @Transactional(readOnly = true)
    public ProductImageDto getPrimaryImage(Long productId) {
        log.debug("Fetching primary image for product {}", productId);

        return productImageRepository.findPrimaryImageByProductId(productId)
            .map(this::convertToDto)
            .orElse(null);
    }

    /**
     * Convert entity to DTO
     */
    private ProductImageDto convertToDto(ProductImage image) {
        return ProductImageDto.builder()
            .id(image.getId())
            .productId(image.getProduct().getId())
            .imageUrl(image.getImageUrl())
            .imageFilename(image.getImageFilename())
            .displayOrder(image.getDisplayOrder())
            .isPrimary(image.getIsPrimary())
            .altText(image.getAltText())
            .fileSize(image.getFileSize())
            .mimeType(image.getMimeType())
            .createdAt(image.getCreatedAt())
            .createdBy(image.getCreatedBy())
            .build();
    }
}
