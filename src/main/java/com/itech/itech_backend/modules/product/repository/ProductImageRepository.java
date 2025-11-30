package com.itech.itech_backend.modules.product.repository;

import com.itech.itech_backend.modules.product.model.ProductImage;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductImageRepository extends JpaRepository<ProductImage, Long> {

    // Find all images for a product
    List<ProductImage> findByProductId(Long productId);

    // Find all images for a product, paginated
    Page<ProductImage> findByProductId(Long productId, Pageable pageable);

    // Find images ordered by display order
    @Query("SELECT pi FROM ProductImage pi WHERE pi.product.id = :productId ORDER BY pi.displayOrder ASC")
    List<ProductImage> findByProductIdOrderByDisplayOrder(@Param("productId") Long productId);

    // Find primary image for a product
    @Query("SELECT pi FROM ProductImage pi WHERE pi.product.id = :productId AND pi.isPrimary = true")
    Optional<ProductImage> findPrimaryImageByProductId(@Param("productId") Long productId);

    // Count images for a product
    long countByProductId(Long productId);

    // Delete all images for a product
    void deleteByProductId(Long productId);

    // Check if product has images
    @Query("SELECT CASE WHEN COUNT(pi) > 0 THEN true ELSE false END FROM ProductImage pi WHERE pi.product.id = :productId")
    boolean hasImages(@Param("productId") Long productId);

    // Find images by product ID and display order range
    @Query("SELECT pi FROM ProductImage pi WHERE pi.product.id = :productId AND pi.displayOrder >= :startOrder AND pi.displayOrder < :endOrder")
    List<ProductImage> findByProductIdAndDisplayOrderRange(
        @Param("productId") Long productId,
        @Param("startOrder") Integer startOrder,
        @Param("endOrder") Integer endOrder
    );

    // Find image by URL
    Optional<ProductImage> findByImageUrl(String imageUrl);

    // Find images created by specific user
    @Query("SELECT pi FROM ProductImage pi WHERE pi.product.id = :productId AND pi.createdBy = :createdBy")
    List<ProductImage> findByProductIdAndCreatedBy(@Param("productId") Long productId, @Param("createdBy") String createdBy);
}
