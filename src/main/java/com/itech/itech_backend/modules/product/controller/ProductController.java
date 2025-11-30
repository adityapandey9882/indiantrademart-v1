package com.itech.itech_backend.modules.product.controller;

import com.itech.itech_backend.modules.product.dto.CreateProductDto;
import com.itech.itech_backend.modules.product.dto.ProductDto;
import com.itech.itech_backend.modules.product.dto.ProductImageDto;
import com.itech.itech_backend.modules.product.dto.SimpleProductDto;
import com.itech.itech_backend.modules.product.dto.UpdateProductDto;
import com.itech.itech_backend.modules.product.model.Product;
import com.itech.itech_backend.modules.product.service.ProductImageService;
import com.itech.itech_backend.modules.product.service.ProductService;
import com.itech.itech_backend.modules.core.model.User;
import com.itech.itech_backend.modules.core.repository.UserRepository;
import com.itech.itech_backend.modules.vendor.model.Vendor;
import com.itech.itech_backend.modules.vendor.repository.VendorRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:3001"})
public class ProductController {

    private final ProductService productService;
    private final ProductImageService productImageService;
    private final UserRepository userRepository;
    private final VendorRepository vendorRepository;

    // =============================
    // PRODUCT CRUD OPERATIONS
    // =============================

    /**
     * Create a new product from simple DTO (frontend format)
     */
    @PostMapping
    public ResponseEntity<?> createProduct(
            @RequestBody SimpleProductDto simpleProductDto,
            Authentication authentication) {
        try {
            log.info("📝 Creating product: {}", simpleProductDto.getName());
            
            // Extract vendor ID from authenticated user
            String userEmail = authentication.getName();
            log.info("Creating product for user: {}", userEmail);
            
            // Find user by email
            User user = userRepository.findByEmail(userEmail)
                    .orElseThrow(() -> new IllegalArgumentException("User not found with email: " + userEmail));
            
            // Find vendor by user ID
            Vendor vendor = vendorRepository.findByUserId(user.getId())
                    .orElseThrow(() -> new IllegalArgumentException("Vendor not found for user: " + userEmail));
            
            Long vendorId = vendor.getId();
            log.info("Creating product for vendor ID: {}", vendorId);
            
            // Convert simple DTO to CreateProductDto
            CreateProductDto createProductDto = simpleProductDto.toCreateProductDto(vendorId);
            
            ProductDto createdProduct = productService.createProduct(createProductDto);
            
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "success", true,
                "message", "Product created successfully",
                "data", createdProduct
            ));
        } catch (IllegalArgumentException e) {
            log.warn("⚠️ Validation error: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
                "success", false,
                "error", "Invalid request",
                "message", e.getMessage()
            ));
        } catch (Exception e) {
            log.error("❌ Error creating product: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
                "success", false,
                "error", "Failed to create product",
                "message", e.getMessage()
            ));
        }
    }

    /**
     * Get all products for current vendor
     */
    @GetMapping("/my-products")
    public ResponseEntity<?> getMyProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            Authentication authentication) {
        try {
            log.info("📦 Fetching products for vendor: {}", authentication.getName());
            
            // Extract vendor ID from authenticated user
            String userEmail = authentication.getName();
            User user = userRepository.findByEmail(userEmail)
                    .orElseThrow(() -> new IllegalArgumentException("User not found with email: " + userEmail));
            Vendor vendor = vendorRepository.findByUserId(user.getId())
                    .orElseThrow(() -> new IllegalArgumentException("Vendor not found for user: " + userEmail));
            
            Pageable pageable = PageRequest.of(page, size);
            // Get this vendor's products
            Page<ProductDto> products = productService.getProductsByVendor(vendor.getId(), pageable);
            
            return ResponseEntity.ok(Map.of(
                "success", true,
                "data", products.getContent(),
                "totalElements", products.getTotalElements(),
                "totalPages", products.getTotalPages(),
                "currentPage", page,
                "size", size
            ));
        } catch (IllegalArgumentException e) {
            log.warn("⚠️ Validation error: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
                "success", false,
                "error", "Invalid request",
                "message", e.getMessage()
            ));
        } catch (Exception e) {
            log.error("❌ Error fetching products: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                "success", false,
                "error", "Failed to fetch products",
                "message", e.getMessage()
            ));
        }
    }

    /**
     * Get product by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getProduct(@PathVariable Long id) {
        try {
            log.debug("Fetching product {}", id);
            
            Optional<ProductDto> product = productService.getProductById(id);
            
            if (product.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                    "success", false,
                    "error", "Product not found",
                    "message", "Product with ID " + id + " not found"
                ));
            }
            
            return ResponseEntity.ok(Map.of(
                "success", true,
                "data", product.get()
            ));
        } catch (Exception e) {
            log.error("❌ Error fetching product: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                "success", false,
                "error", "Failed to fetch product",
                "message", e.getMessage()
            ));
        }
    }

    /**
     * Update product
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody UpdateProductDto updateProductDto,
            Authentication authentication) {
        try {
            log.info("✏️ Updating product {}", id);
            
            ProductDto updatedProduct = productService.updateProduct(id, updateProductDto);
            
            return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Product updated successfully",
                "data", updatedProduct
            ));
        } catch (IllegalArgumentException e) {
            log.warn("⚠️ Invalid product update: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
                "success", false,
                "error", "Invalid update",
                "message", e.getMessage()
            ));
        } catch (Exception e) {
            log.error("❌ Error updating product: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                "success", false,
                "error", "Failed to update product",
                "message", e.getMessage()
            ));
        }
    }

    /**
     * Delete product
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(
            @PathVariable Long id,
            Authentication authentication) {
        try {
            log.info("🗑️ Deleting product {}", id);
            
            productService.deleteProduct(id);
            
            return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Product deleted successfully"
            ));
        } catch (IllegalArgumentException e) {
            log.warn("⚠️ Product not found: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                "success", false,
                "error", "Product not found",
                "message", e.getMessage()
            ));
        } catch (Exception e) {
            log.error("❌ Error deleting product: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                "success", false,
                "error", "Failed to delete product",
                "message", e.getMessage()
            ));
        }
    }

    // =============================
    // PRODUCT STATUS MANAGEMENT
    // =============================

    /**
     * Update product status (active/inactive)
     */
    @PatchMapping("/{id}/status")
    public ResponseEntity<?> updateProductStatus(
            @PathVariable Long id,
            @RequestParam boolean isActive,
            Authentication authentication) {
        try {
            log.info("📊 Updating product {} status to: {}", id, isActive ? "ACTIVE" : "INACTIVE");
            
            Product.ProductStatus status = isActive ? Product.ProductStatus.PUBLISHED : Product.ProductStatus.DRAFT;
            productService.updateProductStatus(id, status, "Status updated by " + authentication.getName());
            
            return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Product status updated successfully",
                "isActive", isActive
            ));
        } catch (IllegalArgumentException e) {
            log.warn("⚠️ Invalid status update: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
                "success", false,
                "error", "Invalid status",
                "message", e.getMessage()
            ));
        } catch (Exception e) {
            log.error("❌ Error updating product status: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                "success", false,
                "error", "Failed to update status",
                "message", e.getMessage()
            ));
        }
    }

    /**
     * Update product visibility
     */
    @PatchMapping("/{id}/visibility")
    public ResponseEntity<?> updateProductVisibility(
            @PathVariable Long id,
            @RequestParam String visibility,
            Authentication authentication) {
        try {
            log.info("👁️ Updating product {} visibility to: {}", id, visibility);
            
            Product.ProductVisibility productVisibility = Product.ProductVisibility.valueOf(visibility.toUpperCase());
            productService.updateProductVisibility(id, productVisibility);
            
            return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Product visibility updated successfully",
                "visibility", visibility
            ));
        } catch (IllegalArgumentException e) {
            log.warn("⚠️ Invalid visibility: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
                "success", false,
                "error", "Invalid visibility",
                "message", "Valid values: PUBLIC, PRIVATE, CATALOG_ONLY, HIDDEN, B2B_ONLY, PREMIUM_ONLY"
            ));
        } catch (Exception e) {
            log.error("❌ Error updating visibility: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                "success", false,
                "error", "Failed to update visibility",
                "message", e.getMessage()
            ));
        }
    }

    // =============================
    // IMAGE MANAGEMENT
    // =============================

    /**
     * Upload product images (max 5)
     */
    @PostMapping(value = "/{id}/images", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> uploadProductImages(
            @PathVariable Long id,
            @RequestParam("images") List<MultipartFile> images,
            Authentication authentication) {
        try {
            log.info("📸 Uploading {} images for product {}", images.size(), id);
            
            if (images.isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "error", "No images provided",
                    "message", "At least one image is required"
                ));
            }
            
            if (images.size() > 5) {
                return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "error", "Too many images",
                    "message", "Maximum 5 images allowed per product"
                ));
            }
            
            List<ProductImageDto> uploadedImages = productImageService.uploadProductImages(
                id, images, authentication.getName()
            );
            
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "success", true,
                "message", "Images uploaded successfully",
                "count", uploadedImages.size(),
                "images", uploadedImages
            ));
        } catch (IllegalArgumentException e) {
            log.warn("⚠️ Invalid image upload: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "error", "Invalid upload",
                "message", e.getMessage()
            ));
        } catch (IOException e) {
            log.error("❌ IO Error uploading images: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                "success", false,
                "error", "File upload error",
                "message", e.getMessage()
            ));
        } catch (Exception e) {
            log.error("❌ Error uploading images: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                "success", false,
                "error", "Failed to upload images",
                "message", e.getMessage()
            ));
        }
    }

    /**
     * Get product images
     */
    @GetMapping("/{id}/images")
    public ResponseEntity<?> getProductImages(@PathVariable Long id) {
        try {
            log.debug("Fetching images for product {}", id);
            
            List<ProductImageDto> images = productImageService.getProductImages(id);
            
            return ResponseEntity.ok(Map.of(
                "success", true,
                "count", images.size(),
                "images", images
            ));
        } catch (IllegalArgumentException e) {
            log.warn("⚠️ Product not found: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                "success", false,
                "error", "Product not found",
                "message", e.getMessage()
            ));
        } catch (Exception e) {
            log.error("❌ Error fetching images: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                "success", false,
                "error", "Failed to fetch images",
                "message", e.getMessage()
            ));
        }
    }

    /**
     * Delete product image
     */
    @DeleteMapping("/{productId}/images/{imageId}")
    public ResponseEntity<?> deleteProductImage(
            @PathVariable Long productId,
            @PathVariable Long imageId,
            Authentication authentication) {
        try {
            log.info("🗑️ Deleting image {} for product {}", imageId, productId);
            
            productImageService.deleteImage(imageId);
            
            return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Image deleted successfully"
            ));
        } catch (IllegalArgumentException e) {
            log.warn("⚠️ Image not found: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                "success", false,
                "error", "Image not found",
                "message", e.getMessage()
            ));
        } catch (IOException e) {
            log.error("❌ IO Error deleting image: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                "success", false,
                "error", "File deletion error",
                "message", e.getMessage()
            ));
        } catch (Exception e) {
            log.error("❌ Error deleting image: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                "success", false,
                "error", "Failed to delete image",
                "message", e.getMessage()
            ));
        }
    }

    /**
     * Set primary image
     */
    @PatchMapping("/images/{imageId}/primary")
    public ResponseEntity<?> setPrimaryImage(
            @PathVariable Long imageId,
            Authentication authentication) {
        try {
            log.info("⭐ Setting image {} as primary", imageId);
            
            productImageService.setPrimaryImage(imageId);
            
            return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Primary image set successfully"
            ));
        } catch (IllegalArgumentException e) {
            log.warn("⚠️ Image not found: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                "success", false,
                "error", "Image not found",
                "message", e.getMessage()
            ));
        } catch (Exception e) {
            log.error("❌ Error setting primary image: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                "success", false,
                "error", "Failed to set primary image",
                "message", e.getMessage()
            ));
        }
    }

    // =============================
    // INVENTORY MANAGEMENT
    // =============================

    /**
     * Update product stock
     */
    @PatchMapping("/{id}/stock")
    public ResponseEntity<?> updateStock(
            @PathVariable Long id,
            @RequestParam int quantity,
            Authentication authentication) {
        try {
            log.info("📊 Updating stock for product {} to: {}", id, quantity);
            
            productService.updateStock(id, quantity);
            
            return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Stock updated successfully",
                "quantity", quantity
            ));
        } catch (Exception e) {
            log.error("❌ Error updating stock: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                "success", false,
                "error", "Failed to update stock",
                "message", e.getMessage()
            ));
        }
    }

    // =============================
    // SEARCH & FILTER
    // =============================

    /**
     * Search products
     */
    @GetMapping("/search")
    public ResponseEntity<?> searchProducts(
            @RequestParam String query,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        try {
            log.info("🔍 Searching products: {}", query);
            
            Pageable pageable = PageRequest.of(page, size);
            Page<ProductDto> results = productService.searchProducts(query, pageable);
            
            return ResponseEntity.ok(Map.of(
                "success", true,
                "query", query,
                "data", results.getContent(),
                "totalElements", results.getTotalElements(),
                "totalPages", results.getTotalPages()
            ));
        } catch (Exception e) {
            log.error("❌ Error searching products: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                "success", false,
                "error", "Search failed",
                "message", e.getMessage()
            ));
        }
    }

    /**
     * Get products by category
     */
    @GetMapping("/category/{category}")
    public ResponseEntity<?> getProductsByCategory(
            @PathVariable String category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        try {
            Pageable pageable = PageRequest.of(page, size);
            Page<ProductDto> products = productService.getProductsByCategory(category, pageable);
            
            return ResponseEntity.ok(Map.of(
                "success", true,
                "category", category,
                "data", products.getContent(),
                "totalElements", products.getTotalElements(),
                "totalPages", products.getTotalPages()
            ));
        } catch (Exception e) {
            log.error("❌ Error fetching products by category: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                "success", false,
                "error", "Failed to fetch products",
                "message", e.getMessage()
            ));
        }
    }
}
