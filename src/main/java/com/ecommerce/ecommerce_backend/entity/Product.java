package com.ecommerce.ecommerce_backend.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "products")
@Data
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sku;
    private String brand;
    private String category;
    private String subCategory;
    private String description;
    private Double price;
    private Double discountPrice;
    private Integer stockQuantity;
    private String color;
    private String size;
    private Double weight;
    private String material;
    private String manufacturer;
    private String warranty;
    private String countryOfOrigin;
}
