package com.itech.itech_backend.modules.buyer.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "buyer_product_image")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BuyerProductImage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String imageUrl;

    @ManyToOne
    private Product product;
}

