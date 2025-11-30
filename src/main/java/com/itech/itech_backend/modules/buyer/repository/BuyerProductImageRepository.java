package com.itech.itech_backend.modules.buyer.repository;

import com.itech.itech_backend.modules.buyer.model.BuyerProductImage;
import com.itech.itech_backend.modules.buyer.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BuyerProductImageRepository extends JpaRepository<BuyerProductImage, Long> {
    List<BuyerProductImage> findByProduct(Product product);
    List<BuyerProductImage> findByProductId(Long productId);
    void deleteByProduct(Product product);
    void deleteByProductId(Long productId);
}

