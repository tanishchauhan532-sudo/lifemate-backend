package com.lifemate.backend.dto;

import com.lifemate.backend.entity.Product;
import java.math.BigDecimal;

public class ProductDTO {
    private Integer id;
    private String name;
    private String description;
    private BigDecimal price;
    private String imageUrl;
    private CategoryDTO category;

    // We create a nested CategoryDTO so the frontend gets the category name easily
    public static class CategoryDTO {
        private Integer id;
        private String name;

        public CategoryDTO(Integer id, String name) {
            this.id = id;
            this.name = name;
        }
        public Integer getId() { return id; }
        public String getName() { return name; }
    }

    // Constructor to easily map from our Database Entity to this DTO
    public ProductDTO(Product product) {
        this.id = product.getId();
        this.name = product.getName();
        this.description = product.getDescription();
        this.price = product.getPrice();
        this.imageUrl = product.getImageUrl();
        this.category = new CategoryDTO(product.getCategory().getId(), product.getCategory().getName());
    }

    // Getters
    public Integer getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public BigDecimal getPrice() { return price; }
    public String getImageUrl() { return imageUrl; }
    public CategoryDTO getCategory() { return category; }
}